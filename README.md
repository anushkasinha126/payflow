# PayFlow — Payment Processing Backend

PayFlow is a backend application built with Java and Spring Boot to explore the design and implementation of a reliable payment-processing system.

The project focuses on backend engineering concepts such as REST API design, authentication, database transactions, idempotency, asynchronous processing, and failure handling.

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot
- **Database:** PostgreSQL
- **ORM:** Spring Data JPA / Hibernate
- **Database Migrations:** Flyway
- **Security:** Spring Security, BCrypt, JWT
- **Message Broker:** Apache Kafka
- **Build Tool:** Maven
- **Containerization:** Docker, Docker Compose
- **Testing:** JUnit

## Architecture

PayFlow follows a **modular monolith architecture**. The application is structured into logical layers, with asynchronous payment processing handled through Kafka.

### Proposed Payment Processing Flow

```mermaid
flowchart TD
    A[Client] --> B[Spring Boot REST API]
    B --> C[Request Validation]
    C --> D[Idempotency Check]
    D --> E[(PostgreSQL)]
    E --> F[Payment: PENDING]
    E --> G[Outbox Event]
    G --> H[Outbox Publisher]
    H --> I[Apache Kafka]
    I --> J[Payment Consumer]
    J --> K[Mock Payment Provider]
    K --> L[Update Payment Status]
    L --> E
    B --> M[Return Payment ID]
    M --> N[Payment Status API]
    N --> E
```

### How It Works

1. The client submits a payment request through the REST API.
2. The backend validates the request and checks the idempotency key to prevent duplicate payments.
3. The payment record and corresponding outbox event are saved in the same database transaction.
4. An outbox publisher publishes the event to Kafka.
5. A Kafka consumer picks up the event and processes the payment using a mock payment provider.
6. The payment status is updated to `SUCCESS` or `FAILED`.
7. The client can retrieve the payment status using the payment ID.

The API is designed to return an HTTP `202 Accepted` response with a payment ID while processing continues asynchronously.

## Database Design

The database is designed around users, payments, and reliable event publishing.

### 1. Users

Stores user registration and authentication information.

| Column | Description |
|---|---|
| `id` | UUID primary key |
| `name` | User's name |
| `email` | Unique email address |
| `password_hash` | BCrypt-hashed password |
| `created_at` | Account creation timestamp |

### 2. Payments

Stores payment details and processing status.

| Column | Description |
|---|---|
| `id` | UUID primary key |
| `user_id` | Foreign key referencing `users.id` |
| `amount` | Payment amount (`NUMERIC(12,2)`) |
| `currency` | Currency code (INR, USD, EUR, GBP) |
| `status` | PENDING, PROCESSING, SUCCESS, FAILED |
| `idempotency_key` | Client-provided key used to identify duplicate requests |
| `request_hash` | Hash of the original request for payload consistency checks |
| `description` | Optional payment description |
| `created_at` | Payment creation timestamp |
| `updated_at` | Last update timestamp |

**Important database constraint:**

A unique constraint on `(user_id, idempotency_key)` ensures that the same user cannot create multiple payments using the same idempotency key.

If a client retries a request because the original response was lost, the backend can return the existing payment instead of creating another one.

### 3. Outbox Events

Stores events that need to be published to Kafka.

| Column | Description |
|---|---|
| `id` | UUID primary key |
| `aggregate_type` | Type of entity associated with the event |
| `aggregate_id` | ID of the associated payment |
| `event_type` | Type of event |
| `payload` | Event data stored as JSONB |
| `created_at` | Event creation timestamp |
| `published` | Indicates whether the event has been published |

The Outbox Pattern helps prevent inconsistencies between database updates and event publishing. The payment and its event are persisted atomically, while publishing is handled separately.

### Database Relationships

- One user can have multiple payments.
- Each payment belongs to exactly one user.
- An outbox event references the payment or aggregate it relates to.

The initial implementation keeps idempotency information inside the `payments` table instead of maintaining a separate idempotency table.

## Implemented Features

- User registration API
- Request validation
- Duplicate email handling
- Centralized exception handling
- Password hashing using BCrypt
- Login API with credential verification
- JWT access token generation
- PostgreSQL integration
- Flyway database migrations
- Docker-based local infrastructure for PostgreSQL and Kafka

## In Progress

- JWT validation and authentication filter
- Stateless authentication and endpoint authorization
- Payment creation and status APIs
- Idempotent payment processing
- Transactional Outbox implementation
- Kafka producer and consumer integration
- Mock payment provider
- Retry and failure-handling mechanisms

## Project Structure

```text
src/main/java/com/payflow/payflow
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
└── service

src/main/resources
└── db/migration
```

The application follows a layered structure:

- **Controller:** Handles incoming HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Defines request and response objects.
- **Config:** Contains application and security configurations.
- **Exception:** Handles application-specific exceptions.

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

3. Configure the required environment variables, including `JWT_SECRET`, and ensure the PostgreSQL connection settings match your local Docker configuration.

4. Run the application:

```bash
./mvnw spring-boot:run
```

## API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/payflow/users` | Register a user | Public |
| POST | `/payflow/auth/login` | Authenticate a user | Public |
| GET | `/payflow/users` | User-related protected endpoint | Authenticated |

Payment endpoints will be added as payment processing is implemented.

## Future Improvements

- Payment refunds
- Improved concurrency handling
- Duplicate event detection
- Retry strategies and dead-letter handling
- Integration and performance testing
- Observability and structured logging

---

**Project Status:** Actively under development.

