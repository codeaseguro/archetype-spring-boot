# Spring Boot REST API

Proyecto generado con el archetype **archetype-spring-boot**. Incluye las capas
típicas ya cableadas para construir una API REST:

- **REST** → `spring-boot-starter-web`
- **ORM** → `spring-boot-starter-data-jpa` (Hibernate) + H2 para el ejemplo
- **Seguridad** → `spring-boot-starter-security` con autenticación **JWT** stateless
- **Validación** → `spring-boot-starter-validation`

El recurso `Product` es solo un ejemplo: reemplázalo por tu dominio real siguiendo
el mismo patrón (Entidad → Repository → DTOs → Service → Controller).

## Estructura

```
src/main/java/<tu.paquete>/
├── Application.java              # Punto de entrada
├── common/                       # Utilidades transversales
│   ├── GlobalExceptionHandler.java   # Errores → RFC 7807 (ProblemDetail)
│   └── ResourceNotFoundException.java
├── product/                      # Recurso de EJEMPLO (reemplazar)
│   ├── Product.java              # Entidad JPA
│   ├── ProductRepository.java    # Repositorio Spring Data
│   ├── ProductDtos.java          # DTOs request/response
│   ├── ProductService.java       # Lógica de negocio
│   └── ProductController.java    # Endpoints REST
└── security/                     # Seguridad JWT
    ├── SecurityConfig.java       # Filter chain, usuarios, encoder
    ├── JwtService.java           # Generar/validar tokens
    ├── JwtAuthenticationFilter.java
    └── AuthController.java        # POST /api/auth/login
```

## Ejecutar

```bash
mvn spring-boot:run
```

La API queda en `http://localhost:8080`. Consola H2 (solo desarrollo):
`http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:archetype`, usuario `sa`).

## Uso de la API

Todos los endpoints bajo `/api/**` requieren JWT, excepto `/api/auth/login`.
Usuario de ejemplo (en memoria, ver `SecurityConfig`): `admin` / `admin123`.

```bash
# 1) Login → obtener token
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# 2) Usar el token en endpoints protegidos
TOKEN="pega-aqui-el-token"
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"name":"Teclado","description":"Mecánico","price":49.90}'

curl http://localhost:8080/api/products -H "Authorization: Bearer $TOKEN"
```

| Método | Ruta                 | Autenticación |
|--------|----------------------|---------------|
| POST   | `/api/auth/login`    | No            |
| GET    | `/api/products`      | Sí            |
| GET    | `/api/products/{id}` | Sí            |
| POST   | `/api/products`      | Sí            |
| PUT    | `/api/products/{id}` | Sí            |
| DELETE | `/api/products/{id}` | Sí            |

## Notas para producción

- **Secreto JWT**: se lee de la variable de entorno `JWT_SECRET` (mín. 32 bytes).
  Genera uno con `openssl rand -base64 48`. Nunca lo dejes en el código.
- Reemplaza H2 por PostgreSQL/MySQL y usa `ddl-auto: validate` con migraciones
  (Flyway/Liquibase).
- Persiste los usuarios (entidad `User` + `UserDetailsService`) en vez del almacén
  en memoria.
- Deshabilita la consola H2 y revisa CORS/CSRF según tu caso.
