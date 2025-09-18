# IRIS Client Spring Boot Project

This project demonstrates calling an external IRIS API using RestTemplate with support for both API Key and Bearer JWT tokens. It also includes Swagger/OpenAPI UI with both authentication schemes declared.

## How to run
1. Install Java 17 and Maven.
2. Replace IRIS endpoint and credentials in `src/main/resources/application.yml`.
3. Build and run:

```bash
mvn clean package
mvn spring-boot:run
```

4. Open Swagger UI: http://localhost:8080/swagger-ui.html

## Endpoints
- `GET /assets` - proxies the IRIS API. Pass `x-api-key` header or `Authorization: Bearer <token>`.
