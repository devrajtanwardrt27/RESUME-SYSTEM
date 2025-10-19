Resume System - Core Backend Component

This project serves as the core backend component for the Resume System, developed as part of the trial task assessment. It provides secure APIs for user authentication and full CRUD (Create, Read, Update, Delete) operations for resume data, enforcing strict user ownership.

🎯 Trial Task Objective Completion

The goal was to conceptualize and develop one core component of the Resume System ecosystem, focusing on Backend Development.

This component successfully delivers:

Authentication & Security: Implemented JWT (JSON Web Token) authentication for secure API access.

Cross-Platform Integration: APIs return structured data (JWT, User ID) for seamless use by frontend and mobile applications.

Resume Data Management: Secured endpoints for managing resume entities.

Authorization: All resume CRUD operations enforce strict ownership checks (findByIdAndUserId), ensuring users can only access their own data.

🛠 Technology Stack

Language: Java 17+

Framework: Spring Boot 3.x

Database: MySQL (Configurable via application.properties)

Dependencies: Spring Data JPA, Spring Security, Lombok, JJWT (JSON Web Token).

Build Tool: Maven

🚀 Getting Started

Follow these steps to set up and run the application locally.

1. Prerequisites

You must have the following software installed:

Java Development Kit (JDK): Version 17 or newer.

Maven: Latest version.

MySQL Database: Running instance for persistent storage.

2. Database Configuration

Create a MySQL database (e.g., resume_db).

Update the src/main/resources/application.properties file with your database credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/resume_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update


3. Build and Run

Navigate to the project root directory.

Build the project using Maven:

mvn clean install


Run the Spring Boot application:

mvn spring-boot:run


The application will start on http://localhost:8080 (or the configured port).

🔑 API Endpoints Documentation

All APIs are exposed under the base path /api/v1/.

1. Authentication Endpoints (/api/v1/auth)

Method

Path

Description

Security

Request Body

Response

POST

/auth/register

Registers a new user account.

Public

{"email": "...", "password": "..."}

Success Message (201 Created)

POST

/auth/login

Authenticates a user and returns a JWT.

Public

{"email": "...", "password": "..."}

JwtAuthResponse (JWT, Type, User ID)

2. Resume Management Endpoints (/api/v1/resumes)

These endpoints are secured and require a valid JWT passed in the Authorization header (Authorization: Bearer <token>).

Method

Path

Description

Security

Request Body

Response

POST

/resumes

Creates a new resume linked to the authenticated user.

Bearer Token

{"title": "...", "content": "..."}

Created Resume Entity (201 Created)

GET

/resumes

Retrieves all resumes owned by the authenticated user.

Bearer Token

None

List<Resume>

GET

/resumes/{id}

Retrieves a specific resume, validated by ID and user ownership.

Bearer Token

None

Single Resume Entity

PUT

/resumes/{id}

Updates an existing resume, validated by ID and user ownership.

Bearer Token

Full Resume Entity

Updated Resume Entity

DELETE

/resumes/{id}

Deletes a specific resume, validated by ID and user ownership.

Bearer Token

None

No Content (204)

💡 Code Design Highlights

Dependency Injection: Uses the modern, recommended Constructor Injection pattern (private final fields with @RequiredArgsConstructor).

Data Transfer Objects (DTOs): Uses DTOs (e.g., JwtAuthResponse, RegisterRequest) to decouple the API contract from the internal Entity model.

Security Principles: Strict separation of security (JWT generation) from business logic, and mandated findByIdAndUserId calls in the service layer to prevent horizontal privilege escalation.
