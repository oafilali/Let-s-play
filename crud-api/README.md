# CRUD API with Spring Boot, MongoDB, and JWT Authentication

This project implements a RESTful CRUD (Create, Read, Update, Delete) API using Spring Boot, MongoDB as the database, and JWT (JSON Web Token) for authentication and authorization. It provides endpoints for managing users and products.

## Features

*   **User Management:**
    *   User registration
    *   User login and JWT token generation
    *   Retrieve user details (admin or self)
    *   Update user details (admin or self)
    *   Delete user (admin only)
*   **Product Management:**
    *   Create new products (admin only)
    *   Retrieve all products
    *   Retrieve product by ID (authenticated users)
    *   Update product details (admin only)
    *   Delete product (admin only)
*   **Authentication & Authorization:**
    *   Secure API endpoints using JWT.
    *   Role-based authorization (USER, ADMIN).

## Technologies Used

*   **Spring Boot:** Framework for building the application.
*   **Spring Security:** For authentication and authorization.
*   **JWT (JSON Web Token):** For secure token-based authentication.
*   **MongoDB:** NoSQL database for data persistence.
*   **Maven:** Build automation tool.
*   **Docker:** For containerizing the MongoDB database.

## Getting Started

### Prerequisites

Before running the application, ensure you have the following installed:

*   **Docker:** For running the MongoDB database.
*   **Java Development Kit (JDK) 17 or higher:** For compiling and running the Spring Boot application.
*   **Apache Maven 3.6.0 or higher:** For building the project.

### Running the Application

1.  **Navigate to the project directory:**
    ```bash
    cd crud-api
    ```
2.  **Start the application:**
    The `start.sh` script will:
    *   Start a MongoDB container using Docker.
    *   Build the Spring Boot application using Maven.
    *   Run the Spring Boot application.
    ```bash
    sh start.sh
    ```
    The application will be accessible at `http://localhost:8080`.

## API Endpoints (Testing with Postman)

The following section outlines the available API endpoints and how to interact with them using Postman.

### 1. Authentication Endpoints

#### Register a User

*   **URL:** `http://localhost:8080/api/auth/register`
*   **Method:** `POST`
*   **Headers:** `Content-Type: application/json`
*   **Body (raw, JSON):**
    ```json
    {
        "username": "testuser",
        "email": "test@example.com",
        "password": "password123",
        "roles": ["USER"]
    }
    ```
    *Note: To register an administrator, change `"roles": ["USER"]` to `"roles": ["ADMIN"]`.*

#### Log In and Get JWT Token

*   **URL:** `http://localhost:8080/api/auth/login`
*   **Method:** `POST`
*   **Headers:** `Content-Type: application/json`
*   **Body (raw, JSON):**
    ```json
    {
        "email": "test@example.com",
        "password": "password123"
    }
    ```
*   **Response:** Contains a JWT token. **Save this token** as it will be used for authenticating subsequent requests.

### 2. Product Endpoints

*   **Authorization:** For endpoints requiring authentication, set the `Authorization` header to `Bearer <YOUR_JWT_TOKEN>`.

#### Get All Products

*   **URL:** `http://localhost:8080/api/products`
*   **Method:** `GET`
*   **Authentication:** None required.

#### Get Product by ID

*   **URL:** `http://localhost:8080/api/products/{productId}`
*   **Method:** `GET`
*   **Authentication:** Required (USER or ADMIN role).

#### Create Product

*   **URL:** `http://localhost:8080/api/products`
*   **Method:** `POST`
*   **Headers:** `Content-Type: application/json`
*   **Body (raw, JSON):**
    ```json
    {
        "name": "Example Product",
        "description": "This is an example product.",
        "price": 29.99
    }
    ```
*   **Authentication:** Required (ADMIN role).

#### Update Product

*   **URL:** `http://localhost:8080/api/products/{productId}`
*   **Method:** `PUT`
*   **Headers:** `Content-Type: application/json`
*   **Body (raw, JSON):**
    ```json
    {
        "name": "Updated Product Name",
        "description": "An updated description for the product.",
        "price": 35.50
    }
    ```
*   **Authentication:** Required (ADMIN role).

#### Delete Product

*   **URL:** `http://localhost:8080/api/products/{productId}`
*   **Method:** `DELETE`
*   **Authentication:** Required (ADMIN role).

### 3. User Endpoints

*   **Authorization:** For endpoints requiring authentication, set the `Authorization` header to `Bearer <YOUR_JWT_TOKEN>`.

#### Get User by ID

*   **URL:** `http://localhost:8080/api/users/{userId}`
*   **Method:** `GET`
*   **Authentication:** Required (ADMIN role or the user themselves).

#### Update User

*   **URL:** `http://localhost:8080/api/users/{userId}`
*   **Method:** `PUT`
*   **Headers:** `Content-Type: application/json`
*   **Body (raw, JSON):**
    ```json
    {
        "username": "updated_username",
        "email": "updated_email@example.com"
    }
    ```
*   **Authentication:** Required (ADMIN role or the user themselves).

#### Delete User

*   **URL:** `http://localhost:8080/api/users/{userId}`
*   **Method:** `DELETE`
*   **Authentication:** Required (ADMIN role).
