package mihail.kurenyshev.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import mihail.kurenyshev.data.*;
import mihail.kurenyshev.repository.TarantoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class GrpcServiceProdImp implements GrpcServiceProd {

    @Autowired
    TarantoolRepository repository;

    @Override
    public PutResponse put(PutRequest putRequest) {
        return repository.save(putRequest);
    }

    @Override
    public GetResponse get(GetRequest getRequest) {
        return repository.get(getRequest);
    }

    @Override
    public DeleteResponse delete(DeleteRequest deleteRequest) {
        return repository.delete(deleteRequest);
    }

    @Override
    public List<RangeResponse> range(RangeRequest rangeRequest) {
        return repository.range(rangeRequest);
    }

    @Override
    public CountResponse count(CountRequest countRequest) {
        return repository.count();
    }
}
