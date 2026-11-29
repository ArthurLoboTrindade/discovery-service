package br.ucsal.scmaf.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Service Discovery do SCMAF (requisito 2 do TED).
 *
 * A Gateway e os 9 microsservicos se registram aqui pelo spring.application.name.
 * A Gateway usa esses nomes para achar cada servico (lb://ponto-service etc.),
 * sem enderecos fixos. Este servico nao tem banco, nem regras de negocio.
 */
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServiceApplication.class, args);
    }
}
