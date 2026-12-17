# Student CRUD API

RESTful backend API for managing student records, built with Java 21, Spring Boot, Spring Data JPA, and PostgreSQL.

## Tech Stack
- **Language:** Java 21
- **Framework:** Spring Boot, Spring Web, Spring Data JPA
- **Database:** PostgreSQL
- **Build Tool:** Maven

## Key Features
- Full CRUD operations (`POST`, `GET`, `PUT`, `PATCH`, `DELETE`)
- Auto-generated primary keys using PostgreSQL identity columns (`GenerationType.IDENTITY`)
- Soft delete using a `deleted` flag so deactivated records remain preserved in the database
- Custom Spring Data JPA derived query methods to automatically filter out soft-deleted rows
- Formatted Hibernate SQL logging for inspecting generated queries

## API Endpoints

Base path: `/api/students`

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/students/create` | Create a new student record |
| `GET` | `/api/students/get?id={id}` | Fetch an active student by ID |
| `GET` | `/api/students/get-all` | Fetch all active (non-deleted) students |
| `PUT` | `/api/students/update?id={id}` | Update an existing active student |
| `PATCH` | `/api/students/delete-soft?id={id}` | Soft delete a student (marks record as deleted) |
| `DELETE` | `/api/students/delete?id={id}` | Permanently remove a student record |

> Note: Check `StudentController.java` if your endpoints use path variables (`/{id}`) instead of query parameters (`?id={id}`).

## Local Setup

1. **Create the PostgreSQL database:**
   ```sql
   CREATE DATABASE student_crud_db;
   ```

2. **Configure database credentials:**
   Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties` and update your PostgreSQL username and password:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/student_crud_db
   spring.datasource.username=postgres
   spring.datasource.password=YOUR_PASSWORD
   ```

3. **Run the application:**
   Open the project in IntelliJ IDEA, let Maven load dependencies from `pom.xml`, and run `StudentCrudApiApplication.java`. The server starts on `http://localhost:8080`.