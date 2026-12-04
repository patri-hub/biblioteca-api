# Biblioteca API

API REST desarrollada con **Java 21** y **Spring Boot** para la gestión del catálogo y préstamos de libros de una biblioteca.

> **Estado del proyecto:** En desarrollo. Actualmente se encuentra implementada la arquitectura base, el CRUD de libros, el filtrado por estado y género, la lógica de préstamo/devolución y el manejo global de excepciones.

---

## Tecnologías utilizadas

- **Java 21**
- **Spring Boot** (Spring Web, Spring Data JPA, Jakarta Validation)
- **H2 Database** (base de datos en memoria para desarrollo y pruebas)
- **Maven**

---

## Arquitectura del proyecto

El proyecto sigue una estructura en capas para separar responsabilidades:

```text
com.patricia.biblioteca_api
├── controller   # Endpoints REST y validación de peticiones HTTP
├── exception    # Manejo centralizado de errores (@RestControllerAdvice)
├── model        # Entidades JPA (Libro) y enumerados (EstadoLibro)
├── repository   # Acceso a datos con Spring Data JPA
└── service      # Lógica de negocio y reglas de estado