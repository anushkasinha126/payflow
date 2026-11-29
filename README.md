# PayFlow – Payment Processing Backend

PayFlow is a backend payment processing system built using Java and Spring Boot. The project focuses on secure API development, reliable payment processing, asynchronous communication, and backend system design.

The goal is to build a scalable backend that can handle payment requests reliably while addressing challenges such as duplicate transactions, concurrent requests, and failure handling.

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot
- **Database:** PostgreSQL
- **ORM:** Spring Data JPA / Hibernate
- **Database Migrations:** Flyway
- **Security:** Spring Security, BCrypt
- **Authentication:** JWT (implementation in progress)
- **Messaging:** Apache Kafka
- **Build Tool:** Maven
- **Containerization:** Docker, Docker Compose
- **Testing:** JUnit

## Features

### Implemented
- User registration API
- Input validation
- Duplicate email handling
- Centralized exception handling
- Password hashing using BCrypt
- Login API with credential verification
- JWT access token generation
- Database schema management using Flyway

### In Progress
- JWT token validation and authentication filter
- Stateless authentication
- Endpoint authorization
- User-level access control
- Payment processing APIs
- Idempotent payment handling
- Asynchronous payment processing using Kafka
- Failure handling and retry mechanisms

## Architecture

The application follows a layered backend architecture:

- **Controller:** Handles incoming HTTP requests.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Separates API request and response models.
- **Config:** Contains application and security configuration.

## Running Locally

### Prerequisites
- Java 17
- Maven
- Docker Desktop
- Git

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/payflow.git
   cd payflow
   ```

2. Start the local infrastructure:

   ```bash
   docker compose up -d
   ```

3. Configure the required environment variables, including:

   ```text
   JWT_SECRET=<base64-encoded-secret>
   ```

   Configure your PostgreSQL credentials to match your local Docker setup.

4. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

   Alternatively, run the `PayflowApplication` class from IntelliJ IDEA.

## API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/payflow/users` | Register a user | Public |
| POST | `/payflow/auth/login` | Authenticate a user | Public |
| GET | `/payflow/users` | Retrieve users | Protected (JWT validation in progress) |

## Project Status

PayFlow is actively under development. The current focus is completing JWT-based authentication and authorization before moving to payment processing and asynchronous transaction handling.

## Future Improvements

- Payment lifecycle management
- Kafka-based event processing
- Idempotency and duplicate request prevention
- Transaction consistency
- Resilience and retry mechanisms
- Integration and concurrency testing
- API documentation

---

**PayFlow** – Building reliable payment systems, one feature at a time.