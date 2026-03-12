# Blog API with JWT Authentication

## 📌 Project Overview

This project is a **Spring Boot REST API** for a blog platform that allows users to register, login securely using **JWT authentication**, and manage blog posts.

The project demonstrates **modern backend development practices** including authentication, authorization, pagination, exception handling, and API documentation using Swagger.

---

## 🚀 Features

### 🔐 Authentication & Security

* User Registration
* User Login
* JWT Token Authentication
* Password Encryption using BCrypt
* Protected API endpoints
* Role-Based Authorization

### 📝 Blog Post APIs

* Create a Post
* Get All Posts
* Pagination Support
* Delete Post
* Admin-only access for certain actions

### ⚙️ Backend Features

* Spring Boot REST API
* Spring Security
* JWT Authentication
* MySQL Database
* Spring Data JPA / Hibernate
* Global Exception Handling
* Swagger API Documentation
* Clean layered architecture

---

## 🛠️ Tech Stack

Backend Framework

* Spring Boot

Security

* Spring Security
* JWT (JSON Web Token)

Database

* MySQL

Persistence

* Spring Data JPA
* Hibernate

API Documentation

* Swagger / OpenAPI

Build Tool

* Maven

---

## 📂 Project Structure

```
src/main/java/com/blogAPI/blogAPI

controller
 ├── AuthController
 └── PostController

service
 ├── AuthService
 └── PostService

repository
 ├── UserRepository
 └── PostRepository

entity
 ├── User
 └── Post

dto
 ├── RegisterRequest
 ├── LoginRequest
 └── AuthResponse

security
 ├── JwtService
 └── JwtFilter

config
 └── SecurityConfig

exception
 ├── ResourceNotFoundException
 └── GlobalExceptionHandler
```

---

## 🔑 Authentication Flow

1. User registers using `/auth/register`
2. User logs in using `/auth/login`
3. Server generates a **JWT Token**
4. Client sends the token in request headers

Example header:

```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints

### Authentication

Register User

```
POST /auth/register
```

Login User

```
POST /auth/login
```

---

### Posts

Create Post

```
POST /posts
```

Get Posts (with pagination)

```
GET /posts?page=0&size=5
```

Delete Post

```
DELETE /posts/{id}
```

---

## 📄 Example Request

Create Post

```
POST /posts
```

Body:

```json
{
  "title": "My First Blog",
  "content": "This is my first blog post"
}
```

---

## 📊 API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive documentation for testing all API endpoints.

---

## ⚠️ Error Handling

Example response when resource is not found:

```json
{
  "message": "Post not found"
}
```

---

## ▶️ Running the Project

1. Clone the repository

```
git clone https://github.com/your-username/blog-api.git
```

2. Configure database in `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/blogdb
spring.datasource.username=root
spring.datasource.password=yourpassword
```

3. Run the application

```
mvn spring-boot:run
```

---

## 📈 Future Improvements

* Frontend integration with React
* Comments system
* Like/Dislike feature
* Image upload for posts
* User profile management

---

## 👨‍💻 Author

Sahibdeep Singh

Backend Developer | Java | Spring Boot
