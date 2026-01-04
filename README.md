# Task 2 – Spring Boot REST API (Products API)

## Description
This project is a simple REST API created using **Spring Boot** as part of the Java course.
The application provides basic CRUD operations (Create, Read, Update, Delete) for managing
products. The API is documented and tested using **Swagger UI** and data is stored in an
**H2 in-memory database**.

---

## Technologies Used
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Swagger 



## Project Structure
- `controller` – REST endpoints for products
- `service` – business logic
- `repository` – database access using JPA
- `entity` – Product entity
- `resources` – application configuration
- `test` – test folder 


## Available API Endpoints

| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/api/v1/products` | Get all products |
| GET | `/api/v1/products/{id}` | Get product by ID |
| POST | `/api/v1/products` | Create new product |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Delete product |

---



## How to Run the Project
1. Open the project in IntelliJ IDEA
2. Run the main class: FirstrestapiApplication.java
3. Open Swagger UI in browser
4. Test all endpoints using Swagger

![task2output.png](screenshot/task2output.png)

## Swagger UI
Swagger UI is used to test and document the API.

URL: http://localhost:8080/swagger-ui/index.html
Database details:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

![overview.png](screenshot/overview.png)


## H2 Database Console
![h2 console.png](screenshot/h2%20console.png)


### Update Product (PUT)
![put.png](screenshot/put.png)


### Create Product (POST)
![post1.png](screenshot/post1.png)

### Get Product by ID (GET)
![get.png](screenshot/get.png)

### Delete Product (DELETE)
![delete.png](screenshot/delete.png)

