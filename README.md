# Notes App Backend

Enterprise-level Notes Application backend built using Spring Boot, PostgreSQL, JWT Authentication, and Railway deployment.

---

# Live Deployment

## Backend URL
https://notes-app-backend-production-338f.up.railway.app

## Swagger API Documentation
https://notes-app-backend-production-338f.up.railway.app/swagger-ui/index.html

---

# Features

- User Authentication with JWT
- Create Notes
- Update Notes
- Delete Notes
- Search Notes
- Tag-based Note Search
- PostgreSQL Database Integration
- Spring Security Integration
- Swagger/OpenAPI Documentation
- Railway Cloud Deployment
- Layered Enterprise Architecture

---

# Tech Stack

## Backend
- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA
- Hibernate
- Maven

## Database
- PostgreSQL

## Authentication
- JWT (JSON Web Token)

## Deployment
- Railway

## API Documentation
- Swagger / OpenAPI

---

# Project Architecture

The project follows a layered enterprise-style architecture:

```text
src/main/java/com/soumith/notesapp
│
├── controller
├── config
├── core
├── exception
├── infrastructure
│   ├── domain
│   │   ├── model
│   │   └── repository
├── security
├── util
```

---

# API Endpoints

## Notes APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /notes | Get all notes |
| GET | /notes/{id} | Get note by ID |
| POST | /notes | Create note |
| PUT | /notes/{id} | Update note |
| DELETE | /notes/{id} | Delete note |
| GET | /notes/search | Search notes |
| GET | /notes/tag | Search notes by tag |

---

# Security

The application uses Spring Security with JWT Authentication.

Protected endpoints require authentication tokens.

Swagger UI is available for API testing.

---

# Database Configuration

The application uses PostgreSQL hosted on Railway.

Environment variables are configured securely using Railway Variables.

---

# Running Locally

## Clone Repository

```bash
git clone https://github.com/soumithgoli6/notes-app-backend.git
```

## Navigate to Project

```bash
cd notes-app-backend
```

## Run Application

```bash
./mvnw spring-boot:run
```

---

# Deployment

The backend is deployed on Railway with:

- Public domain
- PostgreSQL integration
- Environment variables
- Continuous deployment via GitHub

---

# Future Improvements

- Frontend Integration
- Docker Support
- CI/CD Pipelines
- Refresh Token Authentication
- Role-Based Authorization
- File Upload Support

---

# Author

Soumith Goli

GitHub:
https://github.com/soumithgoli6