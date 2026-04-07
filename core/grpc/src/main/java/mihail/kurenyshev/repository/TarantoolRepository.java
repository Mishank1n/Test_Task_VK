package mihail.kurenyshev.repository;

import com.google.protobuf.BytesValue;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.tarantool.client.crud.Condition;
import io.tarantool.client.crud.ConditionOperator;
import io.tarantool.client.crud.TarantoolCrudClient;
import io.tarantool.client.crud.TarantoolCrudSpace;
import io.tarantool.client.crud.options.SelectOptions;
import io.tarantool.mapping.Tuple;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mihail.kurenyshev.data.*;
import mihail.kurenyshev.exception.TarantoolRepositoryException;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class TarantoolRepository {

    private static final String SPACE = "kv";
    private static final int BATCH_SIZE = 1000;

    private final TarantoolCrudClient client;

    private TarantoolCrudSpace space() {
        return client.space(SPACE);
    }

    // ── Tuple mapping ─────────────────────────────────────────────

    @JsonFormat(shape = JsonFormat.Shape.ARRAY)
    @Data
    public static class KvTuple {
        private String key;
        private byte[] value;
    }

    // ── PUT ──────────────────────────────────────────────────────

    public PutResponse save(PutRequest request) {
        try {
            KvTuple tuple = new KvTuple();
            tuple.setKey(request.getKey());
            tuple.setValue(request.hasValue()
                    ? request.getValue().getValue().toByteArray()
                    : null
            );

            space().replace(tuple).join();

            PutResponse.Builder resp = PutResponse.newBuilder()
                    .setKey(request.getKey());

            if (request.hasValue()) {
                resp.setValue(request.getValue());
            }

            return resp.build();

        } catch (Exception e) {
            log.error("PUT failed {}", request.getKey(), e);
            throw new TarantoolRepositoryException("PUT failed"+e.getLocalizedMessage());
        }
    }

    // ── GET ──────────────────────────────────────────────────────

    public GetResponse get(GetRequest request) {
        try {
            Tuple<KvTuple> tuple = space()
                    .get(request.getKey(), KvTuple.class)
                    .join();

            if (tuple == null) {
                return GetResponse.newBuilder()
                        .setFound(false)
                        .build();
            }

            KvTuple data = tuple.get();

            GetResponse.Builder resp = GetResponse.newBuilder()
                    .setFound(true);

            if (data.getValue() != null) {
                resp.setValue(BytesValue.of(
                        com.google.protobuf.ByteString.copyFrom(data.getValue())
                ));
            }

            return resp.build();

        } catch (Exception e) {
            log.error("GET failed {}", request.getKey(), e);
            throw new TarantoolRepositoryException("GET failed"+e.getLocalizedMessage());
        }
    }

    // ── DELETE ───────────────────────────────────────────────────

    public DeleteResponse delete(DeleteRequest request) {
        try {
            space().delete(request.getKey()).join();

            return DeleteResponse.newBuilder()
                    .setKey(request.getKey())
                    .build();

        } catch (Exception e) {
            log.error("DELETE failed {}", request.getKey(), e);
            throw new TarantoolRepositoryException("DELETE failed"+e.getLocalizedMessage());
        }
    }

    // ── RANGE ────────────────────────────────────────────────────

    public List<RangeResponse> range(RangeRequest request) {
        try {
            List<RangeResponse> result = new ArrayList<>();

            String lastKey = request.getKeySince();
            boolean first = true;

            SelectOptions options = SelectOptions.builder()
                    .withFirst(BATCH_SIZE)
                    .build();

            while (true) {

                Condition condition = new Condition(
                        first ? ConditionOperator.GREATER_EQ : ConditionOperator.GREATER,
                        "key",
                        lastKey
                );

                List<Tuple<KvTuple>> batch = space()
                        .select(Collections.singletonList(condition), options, KvTuple.class)
                        .join();

                if (batch == null || batch.isEmpty()) break;

                for (Tuple<KvTuple> tuple : batch) {

                    KvTuple data = tuple.get();
                    if (data == null) continue;

                    String key = data.getKey();

                    if (key.compareTo(request.getKeyTo()) > 0) {
                        return result;
                    }

                    RangeResponse.Builder resp = RangeResponse.newBuilder()
                            .setKey(key);

                    if (data.getValue() != null) {
                        resp.setValue(BytesValue.of(
                                com.google.protobuf.ByteString.copyFrom(data.getValue())
                        ));
                    }

                    result.add(resp.build());

                    lastKey = key;
                    first = false;
                }

                if (batch.size() < BATCH_SIZE) break;
            }

            return result;

        } catch (Exception e) {
            log.error("RANGE failed", e);
            throw new TarantoolRepositoryException("RANGE failed"+e.getLocalizedMessage());
        }
    }

    // ── COUNT ────────────────────────────────────────────────────

    public CountResponse count() {
        try {
            Integer count = space().count(Collections.emptyList()).join();

            return CountResponse.newBuilder()
                    .setCount(count.longValue())
                    .build();

        } catch (Exception e) {
            log.error("COUNT failed", e);
            throw new TarantoolRepositoryException("COUNT failed"+e.getLocalizedMessage());
        }
    }
}