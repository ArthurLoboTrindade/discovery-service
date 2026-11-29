# discovery-service

Service Discovery do SCMAF (Eureka Server). A Gateway e os 9 microsserviços se registram aqui.

Spring Boot 4.1.3 · Java 21 · Spring Cloud 2025.1.4

## Como rodar

```bash
./mvnw spring-boot:run
```

Painel: <http://localhost:8761>
Saúde: <http://localhost:8761/actuator/health>

| Variável | Padrão | Para quê |
|---|---|---|
| `SERVER_PORT` | `8761` | Porta do Eureka |
| `EUREKA_HOSTNAME` | `localhost` | No Docker, o nome do container |
| `EUREKA_SELF_PRESERVATION` | `false` | `true` mantém no painel serviços que pararam de responder |

## Como um serviço se registra

Dependência `spring-cloud-starter-netflix-eureka-client` e, no `application.yaml`:

```yaml
spring:
  application:
    name: ponto-service   # nome registrado e usado pela Gateway (lb://ponto-service)

eureka:
  client:
    service-url:
      defaultZone: ${EUREKA_URL:http://localhost:8761/eureka}
```

O endereço termina em `/eureka`. Suba o discovery-service antes dos outros serviços.

## Portas combinadas

| Serviço | Porta |
|---|---|
| discovery-service | 8761 |
| gateway-service | 8080 |
| demais serviços | 8081 a 8089 |
