# Product Service

## 📌 Description
This service manages product information and inventory in the Ecommerce System.

## ⚙️ Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL

## 🚀 Features
- Create Product
- Get Product by ID
- Reduce Product Stock

## 🔗 API Endpoints

### Get Product
GET /products/{id}

### Reduce Stock
PUT /products/{id}/reduce-stock?quantity=5

## ▶️ How to Run

```bash
mvn clean install
mvn spring-boot:run
