# CRUDClinica

Aplicación web CRUD para la gestión de pacientes de una clínica. Permite listar pacientes, crear uno nuevo, editarlo y eliminarlo mediante vistas Thymeleaf, con persistencia en MySQL a través de Spring Data JPA.

## Tecnologías

- Java 21
- Spring Boot 3.4.2 (Spring Web, Spring Data JPA y Thymeleaf)
- MySQL
- Maven
- Lombok

## Cómo ejecutarlo

Requisitos: JDK 21, Maven (o el wrapper `./mvnw` incluido) y un servidor MySQL en marcha.

1. Crea en MySQL la base de datos que vayas a usar.
2. Revisa `src/main/resources/application.properties` y ajusta la URL de conexión, el usuario y la contraseña a tu entorno local. No publiques credenciales reales en el repositorio.
3. Desde la raíz del proyecto, ejecuta:

```bash
./mvnw spring-boot:run
```

4. Abre en el navegador la ruta de pacientes: `http://localhost:8080/pacientes`.

## Estructura básica

```text
src/main/java/com/mario/pacientes/
├── controller/   # PacientesController: rutas /pacientes
├── model/        # Entidad Paciente
├── repository/   # Repositorio JPA de pacientes
└── PacientesApplication.java
src/main/resources/
├── templates/pacientes/  # Vistas Thymeleaf (listado y formulario)
└── application.properties
```

## Nota

Proyecto de aprendizaje desarrollado durante el ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM), orientado a practicar Spring Boot, JPA y el patrón MVC con Thymeleaf.
