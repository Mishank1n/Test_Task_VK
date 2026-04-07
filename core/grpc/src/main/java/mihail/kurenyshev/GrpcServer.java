package mihail.kurenyshev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GrpcServer {
    public static void main(String[] args) {
        SpringApplication.run(GrpcServer.class, args);
    }
}