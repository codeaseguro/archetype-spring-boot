# archetype-spring-boot

[![Maven Central](https://img.shields.io/maven-central/v/io.github.codeaseguro/archetype-spring-boot?label=Maven%20Central)](https://central.sonatype.com/artifact/io.github.codeaseguro/archetype-spring-boot)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](https://www.apache.org/licenses/LICENSE-2.0)

Maven **Archetype** para generar rápidamente proyectos Spring Boot de **APIs REST**
con persistencia (**JPA/ORM**) y **seguridad (JWT)** ya configuradas.

Al generar un proyecto obtienes un esqueleto minimalista pero funcional (compila y
corre), listo para reemplazar el recurso de ejemplo por tu dominio real.

## 📦 Publicado en Maven Central

Este archetype está disponible en **Maven Central**, así que **no necesitás clonar
este repositorio** para usarlo. Con Maven instalado, generá un proyecto nuevo con un
solo comando:

```bash
mvn archetype:generate \
  -DarchetypeGroupId=io.github.codeaseguro \
  -DarchetypeArtifactId=archetype-spring-boot \
  -DarchetypeVersion=1.0.0
```

Coordenadas:

| | |
|---|---|
| `archetypeGroupId` | `io.github.codeaseguro` |
| `archetypeArtifactId` | `archetype-spring-boot` |
| `archetypeVersion` | `1.0.0` |

> Clonar este repo solo hace falta si querés **modificar el archetype** en sí (ver la
> sección "Instalar el archetype en tu repositorio local" más abajo).

## ¿Qué genera?

Un proyecto Spring Boot con:

| Componente   | Detalle |
|--------------|---------|
| Spring Boot  | 4.1.1 |
| Java         | 25 |
| Web / REST   | `spring-boot-starter-web` |
| ORM          | `spring-boot-starter-data-jpa` (Hibernate) |
| Seguridad    | `spring-boot-starter-security` + JWT (jjwt 0.12.6), stateless |
| Validación   | `spring-boot-starter-validation` |
| BD de ejemplo| H2 en memoria |

Incluye un CRUD de ejemplo (`Product`), login con JWT (`/api/auth/login`) y manejo
global de errores (RFC 7807). Ver el `README.md` que se genera dentro del proyecto
para el detalle de endpoints y uso.

## Estructura de este archetype

```
archetype-spring-boot/
├── pom.xml                                     # packaging: maven-archetype
└── src/main/resources/
    ├── META-INF/maven/archetype-metadata.xml   # descriptor (fileSets, filtrado)
    └── archetype-resources/                    # PLANTILLA del proyecto generado
        ├── pom.xml                             # usa ${groupId} ${artifactId} ${version}
        ├── README.md
        ├── .gitignore
        └── src/
            ├── main/java/                      # usa ${package} (fileSet packaged)
            ├── main/resources/application.yml
            └── test/java/
```

## Requisitos

- JDK 25+
- Maven 3.9+

## 1. Instalar el archetype en tu repositorio local

Desde esta carpeta (`archetype-spring-boot/`):

```bash
mvn clean install
```

Esto publica el archetype en tu `~/.m2/repository` con estas coordenadas:

- `archetypeGroupId` = `io.github.codeaseguro`
- `archetypeArtifactId` = `archetype-spring-boot`
- `archetypeVersion` = `1.0.0`

## 2. Generar un proyecto nuevo

En la carpeta donde quieras crear el proyecto, en **modo interactivo**:

```bash
mvn archetype:generate \
  -DarchetypeGroupId=io.github.codeaseguro \
  -DarchetypeArtifactId=archetype-spring-boot \
  -DarchetypeVersion=1.0.0
```

Maven te pedirá `groupId`, `artifactId`, `version` y `package` de **tu** proyecto.

O en **modo no interactivo** (todo en un comando):

```bash
mvn archetype:generate \
  -DarchetypeGroupId=io.github.codeaseguro \
  -DarchetypeArtifactId=archetype-spring-boot \
  -DarchetypeVersion=1.0.0 \
  -DgroupId=com.miempresa \
  -DartifactId=mi-api \
  -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=com.miempresa.miapi \
  -DinteractiveMode=false
```

- `groupId` / `artifactId` / `version`: coordenadas Maven de tu proyecto.
- `package`: paquete base de tu código (p. ej. `com.miempresa.miapi`). El código de
  ejemplo se genera bajo este paquete.

## 3. Ejecutar el proyecto generado

```bash
cd mi-api
mvn spring-boot:run
```

La API queda en `http://localhost:8080`. Sigue el `README.md` del proyecto generado
para probar el login y los endpoints.

## Detalles de plantilla (para mantener el archetype)

- Los `.java` se filtran con Velocity y usan `${package}` (fileSet `packaged="true"`,
  por eso no llevan carpetas de paquete en `archetype-resources/src/main/java`).
- Los placeholders de Spring en Java (p. ej. `@Value("${app.jwt.secret}")`) van
  **escapados** (`\${...}`) para que Velocity no los procese.
- `application.yml` se copia **sin filtrar**, preservando placeholders como
  `${JWT_SECRET:...}`.
- Las coordenadas del proyecto generado se toman de las variables `${groupId}`,
  `${artifactId}` y `${version}` en `archetype-resources/pom.xml`.

## Personalizar el archetype

Edita los archivos dentro de `archetype-resources/` (código, dependencias,
`application.yml`) y vuelve a ejecutar `mvn clean install`. Puedes verificar los
cambios generando un proyecto de prueba (paso 2) y compilándolo.
