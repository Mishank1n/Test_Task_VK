package mihail.kurenyshev.config;

import io.tarantool.client.TarantoolClient;
import io.tarantool.client.crud.TarantoolCrudClient;
import io.tarantool.client.factory.TarantoolCrudClientBuilder;
import io.tarantool.client.factory.TarantoolFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TarantoolConfig {

    private static final Logger log = LoggerFactory.getLogger(TarantoolConfig.class);

    @Value("${tarantool.host:localhost}")
    private String host;

    @Value("${tarantool.port:3301}")
    private int port;

    @Value("${tarantool.user:user}")
    private String user;

    @Value("${tarantool.password:password}")
    private String password;

    @Value("${tarantool.connect-timeout-ms:3000}")
    private int connectTimeoutMs;

    @Bean
    public TarantoolCrudClient tarantoolCrudClient() throws Exception {
        return TarantoolFactory.crud()
                .withHost(host)
                .withPort(port)
                .withUser(user)
                .withPassword(password)
                .withConnectTimeout(connectTimeoutMs)
                .build();
    }
}