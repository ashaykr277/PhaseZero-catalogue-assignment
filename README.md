A simple Spring Boot backend application for managing a product catalog.
Supports adding products, listing products, searching, filtering, sorting, and calculating total inventory value.

<!-- Features -->

Add new product

Get all products

Search by product name

Filter by category

Sort products by price (ascending)

Calculate total inventory value

Validation for fields

Custom exception handling

Consistent API response structure

<!-- Technologies Used -->

Java 17

Spring Boot

Spring Web

Spring Data JPA

Spring Validation

PostgreSQL

Maven

<!-- API Endpoints -->
1. Add Product

POST /api/products

Body:

{
  "partNumber": "PN100",
  "partName": "Hydraulic Filter",
  "category": "Filters",
  "price": 120,
  "stock": 10
}

2. Get All Products

GET /api/products

3. Search Products

GET /api/products/search?name=value

4. Filter Products

GET /api/products/filter?category=value

5. Sort By Price

GET /api/products/sort/price

6. Inventory Value

GET /api/products/inventory/value

<!-- Database Setup -->

Create PostgreSQL database:

CREATE DATABASE catalogDb;


Update application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/catalogDb
spring.datasource.username=postgres
spring.datasource.password=yourPassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

<!-- Project Structure -->
controller/
service/
dao/
repository/
entity/
dto/
exceptions/

<!-- Business Rules -->

partName stored in lowercase

partNumber must be unique

price ≥ 0

stock ≥ 0

<!-- Testing -->

Use Postman to test all endpoints.
Server runs on default port:

http://localhost:8080

<!-- Completed For PhaseZero Assignment -->

This project meets all requirements including:
✔ REST API design
✔ Validations
✔ Error handling
✔ Sorting & filtering
✔ Professional folder structure