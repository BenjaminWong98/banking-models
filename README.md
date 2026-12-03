# Banking Models

This repository provides shared Spring Data R2DBC entity records for the banking services. It keeps table mappings consistent between services that use the same SQL Server database.

| Entity | Table | Consumers |
| --- | --- | --- |
| `UserEntity` | `users` | Auth and user services |
| `PaymentEntity` | `payments` | Transaction service |

These records model database rows. Controllers should use response DTOs for public payloads; for example, `UserEntity` carries the stored password hash. Database schema and migrations are not provided here.

## Use in a service

```xml
<dependency>
    <groupId>com.benjaminwong.portfolio</groupId>
    <artifactId>banking-models</artifactId>
</dependency>
```

The banking parent imports the BOM that manages the artifact version. To build the JAR locally, use **JDK 21**, install the banking BOM and parent POM, then run `mvn install` from this repository.
