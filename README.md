# Spring Boot CRUD Operations

## About the Project

This is a beginner-level Spring Boot project created to practice and understand CRUD operations.

CRUD stands for:

- **Create** – Add new Todo records.
- **Read** – Retrieve existing Todo records.
- **Update** – Modify existing Todo records.
- **Delete** – Remove Todo records.

The project demonstrates how to build REST APIs using Spring Boot.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Spring Web
- H2 Database
- Maven

## Features

- Create a new Todo.
- Get a Todo by its ID.
- Get all Todo records.
- Update an existing Todo.
- Delete a Todo.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/todos` | Create a new Todo |
| GET | `/todos` | Get all Todo records |
| GET | `/todos/{id}` | Get a Todo by ID |
| PUT | `/todos/{id}` | Update a Todo |
| DELETE | `/todos/{id}` | Delete a Todo |

*Note: Adjust the endpoint paths if your controller uses different mappings.*

## Project Structure

```text
src
 └── main
     ├── java
     │   └── com.example.helloworld
     │       ├── TodoController.java
     │       ├── TodoService.java
     │       ├── TodoRepository.java
     │       └── models
     │           └── Todo.java
     └── resources
         └── application.properties
```

## How to Run the Project

1. Clone this repository:

   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   ```

2. Open the project using IntelliJ IDEA.

3. Make sure Java and Maven are installed.

4. Run the Spring Boot application.

5. Test the REST API endpoints using Postman.

## Learning Objectives

Through this project, I am learning:

- Spring Boot fundamentals.
- REST API development.
- HTTP methods (GET, POST, PUT, DELETE).
- Controller, Service, and Repository layers.
- Dependency Injection.
- Spring Data JPA.
- h2-Database integration.
- Postgresql Database integration
- Paginated feature Developed
## Author

Software Engineering Undergraduate

