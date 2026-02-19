📦 Product Catalog REST API (Spring Boot + Docker)
📖 Overview

This project is a production-style backend REST API for managing products and categories in an e-commerce system.
It demonstrates modern backend engineering practices including layered architecture, validation, testing, and containerized deployment.

The API allows clients to create, retrieve, update, and delete categories and products, with pagination support and relational mapping.

🚀 Features

Category CRUD APIs

Product CRUD APIs

Many-to-One relationship (Product → Category)

DTO based request/response mapping

Input validation (Bean Validation)

Global exception handling

Pagination & sorting

Automatic database seeding

Unit & integration tests

Dockerized deployment with PostgreSQL

🛠 Tech Stack

Java 17

Spring Boot 3

Spring Data JPA / Hibernate

PostgreSQL

H2 (testing)

JUnit & Mockito

Docker & Docker Compose

▶️ Running the Application
1️⃣ Clone repository
git clone <your-repo-link>
cd productcatalog

2️⃣ Start using Docker
docker compose up --build

Application runs at:

http://localhost:8080

📡 API Endpoints
Categories
Method Endpoint Description
POST /api/categories Create category
GET /api/categories Get all categories
GET /api/categories/{id} Get category by id
PUT /api/categories/{id} Update category
DELETE /api/categories/{id} Delete category
Products
Method Endpoint Description
POST /api/products Create product
GET /api/products?page=0&size=5 Get paginated products
GET /api/products/{id} Get product by id
PUT /api/products/{id} Update product
DELETE /api/products/{id} Delete product
🧪 Running Tests
./mvnw test

🐳 Database

On startup the database is automatically seeded with sample data:

2 Categories

5 Products

📌 Notes

This project follows clean architecture principles:

Controller → Service → Repository → Database

Entities are never exposed directly; DTOs are used for safe API contracts.
