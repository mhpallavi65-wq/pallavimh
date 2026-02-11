# Order Service (Ready-to-run)

## Overview
This is a Spring Boot 3.x Order Service module pre-configured to use MySQL `mall_db` database.

## How to use
1. Ensure MySQL is running and you created the DB:
   ```sql
   CREATE DATABASE mall_db;
   ```
2. Update `src/main/resources/application.properties` if your MySQL credentials differ.
3. Build and run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
4. Swagger UI: http://localhost:8082/swagger-ui/index.html
5. API endpoints:
   - GET /orders
   - GET /orders/{id}
   - POST /orders
   - PUT /orders/{id}
   - DELETE /orders/{id}
   - GET /orders/pdf/inverse  (Download PDF of orders in inverse order)

