package br.ucsal.scmaf.discovery;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** Garante que o Eureka Server sobe com a configuracao do application.yaml. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DiscoveryServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
