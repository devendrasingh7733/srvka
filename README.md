# Product REST API

## Tech Stack
- Java 17 Spring Boot JPA MySQL Swagger OpenAPI Security

## Features
- Implemented all crud apis for product
- Input validation for all fields 
- Global exception handling
- Basic authentication
- Swagger documentation

## Run Application
1. Create DB `srvka`
2. Update application.properties
3. mvn clean install OR mvn clean install -DskipTests
4. Run: mvn spring-boot:run

Ensure that authentication should work and use username as "user" and password generated during project inititalization.

## API Docs
http://localhost:8080/swagger-ui.html

http://localhost:8080/products = To get all products 
http://localhost:8080/products/id = To get particular product by id 
http://localhost:8080/products = To add a product with body
http://localhost:8080/products/id = To update product with method type
http://localhost:8080/products/id = To delete

