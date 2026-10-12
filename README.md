# 📦 Product Catalog REST API

**A production-style REST API built with Spring Boot, PostgreSQL, and Docker.**

## 📖 Overview

The **Product Catalog REST API** is a backend application for managing products and categories in an e-commerce system. It demonstrates modern backend development practices, including layered architecture, input validation, exception handling, automated testing, and containerized deployment.

The API supports complete CRUD operations for products and categories, pagination, sorting, and relational mapping between products and categories.

## 🚀 Features

- **Category Management** – Create, retrieve, update, and delete categories.
- **Product Management** – Perform CRUD operations on products.
- **Entity Relationships** – Many-to-One relationship between products and categories.
- **DTO-Based Mapping** – Separate request/response objects from database entities.
- **Input Validation** – Validate incoming requests using Bean Validation.
- **Global Exception Handling** – Handle application errors consistently.
- **Pagination & Sorting** – Retrieve product data efficiently.
- **Automatic Database Seeding** – Populate the database with sample data at startup.
- **Automated Testing** – Unit and integration tests using JUnit and Mockito.
- **Containerized Deployment** – Run the application and PostgreSQL using Docker Compose.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3 | Backend application framework |
| Spring Data JPA | Database access and persistence |
| Hibernate | ORM implementation |
| PostgreSQL | Production database |
| H2 Database | Testing database |
| JUnit & Mockito | Automated testing |
| Maven | Dependency management and build |
| Docker & Docker Compose | Containerization and deployment |

## 📂 Project Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.

```text
Client
  │
  ▼
Controller Layer
  │
  ▼
Service Layer
  │
  ▼
Repository Layer
  │
  ▼
PostgreSQL Database
```

**Layer responsibilities:**

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Manages database operations using Spring Data JPA.
- **Entity:** Represents database tables and relationships.
- **DTO:** Defines the API request and response structures.
- **Exception Handler:** Provides consistent error responses.

## ⚙️ Getting Started

### Prerequisites

Ensure the following tools are installed:

- Java 17 or later
- Docker and Docker Compose
- Git

### 1. Clone the Repository

```bash
git clone <repository-url>
cd productcatalog
```

Replace `<repository-url>` with your actual Git repository URL.

### 2. Start the Application

Build and run the application using Docker Compose:

```bash
docker compose up --build
```

The API will be available at:

**Base URL:** `http://localhost:8080`

To stop the application, run:

```bash
docker compose down
```

## 📡 API Endpoints

### Category APIs

Base path: `/api/categories`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/categories` | Create a category |
| `GET` | `/api/categories` | Retrieve all categories |
| `GET` | `/api/categories/{id}` | Retrieve a category by ID |
| `PUT` | `/api/categories/{id}` | Update a category |
| `DELETE` | `/api/categories/{id}` | Delete a category |

### Product APIs

Base path: `/api/products`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/products` | Create a product |
| `GET` | `/api/products?page=0&size=5` | Retrieve paginated products |
| `GET` | `/api/products/{id}` | Retrieve a product by ID |
| `PUT` | `/api/products/{id}` | Update a product |
| `DELETE` | `/api/products/{id}` | Delete a product |

**Example pagination request:**

```http
GET http://localhost:8080/api/products?page=0&size=5
```

The API supports pagination, with optional sorting where implemented.

## 🧪 Running Tests

Run the automated test suite using the Maven Wrapper:

```bash
./mvnw test
```

On Windows Command Prompt or PowerShell, use:

```bash
mvnw.cmd test
```

The project uses JUnit and Mockito for testing, with H2 available for test database configuration.

## 🐳 Database Configuration

The application uses **PostgreSQL** as its primary database and **H2** for testing.

On startup, the database is automatically seeded with sample data:

- **2 categories**
- **5 products**

Docker Compose manages the application and database containers.

## 🏗️ Design Principles

The project follows backend engineering best practices:

- Separation of concerns through layered architecture.
- DTOs to prevent direct exposure of persistence entities.
- Bean Validation for request validation.
- Centralized exception handling.
- Relational data modeling using JPA.
- Automated tests to improve reliability.
- Containerized deployment for consistent environments.

## 🎯 Project Objective

This project demonstrates practical knowledge of **Java, Spring Boot, REST API development, relational databases, testing, and Docker**. It serves as a foundation for building scalable and maintainable backend services for e-commerce applications.

## 👨‍💻 Future Enhancements

- API documentation using Swagger/OpenAPI.
- Authentication and authorization using Spring Security.
- Search and filtering for products.
- Database migrations using Flyway or Liquibase.
- CI/CD pipeline integration.
- Production-ready logging and monitoring.

---

**Built with Java, Spring Boot, PostgreSQL, and Docker.**
