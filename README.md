# Mini E-Commerce Backend

Spring Boot 3 + JPA + PostgreSQL API.

## API

Products:
- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/products`
- `DELETE /api/products/{id}`

Orders:
- `POST /api/orders`

## Build container image (Jib)

```bash
mvn -B compile jib:build
```

## Run

Set environment variables for PostgreSQL:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/miniecom
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=postgres
mvn spring-boot:run
```

Optional local dev with H2:

```bash
SPRING_PROFILES_ACTIVE=local mvn spring-boot:run
```
