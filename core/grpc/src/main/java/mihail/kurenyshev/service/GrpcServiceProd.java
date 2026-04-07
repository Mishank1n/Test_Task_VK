package mihail.kurenyshev.service;

import mihail.kurenyshev.data.*;

import java.util.List;

public interface GrpcServiceProd {
    PutResponse put(PutRequest putRequest);

    GetResponse get(GetRequest getRequest);

    DeleteResponse delete(DeleteRequest deleteRequest);

    List<RangeResponse> range(RangeRequest rangeRequest);

    CountResponse count(CountRequest countRequest);
}
