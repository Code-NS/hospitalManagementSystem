# Spring Boot Web - Hospital Management System

A robust, enterprise-grade backend application for hospital management built with **Spring Boot 3**, **Spring Data JPA**, and **PostgreSQL**.

---

## 🚀 Features

- **RESTful API & Exception Handling**:
  - Full CRUD REST API for Patients under `/api/v1/patients`.
  - Global error handling with `@RestControllerAdvice` and standard error responses.
  - Interface-based & DTO-based projections exposed via API endpoints.
- **Entity Relationships & JPA Mappings**:
  - `Patient` ↔ `Insurance`: One-to-One bidirectional mapping with cascade and orphan removal.
  - `Patient` ↔ `Appointment`: One-to-Many relationship.
  - `Doctor` ↔ `Appointment`: One-to-Many relationship.
  - `Doctor` ↔ `Department`: Many-to-Many bidirectional relationship.
- **Advanced Querying & Projections**:
  - **Interface-based Projections**: Lightweight read operations via `IPatientInfo`.
  - **Class-based DTO Projections**: Type-safe constructor queries via `CPatientInfo`.
  - **Dynamic Aggregations**: Grouping and sorting statistics (e.g., blood group distribution with `BloodGroupStats`).
  - **Optimized Fetching**: Eager left-join fetching (`LEFT JOIN FETCH`) to prevent N+1 query problems.
- **Service Layer & Transaction Management**:
  - Appointment scheduling and coordination across doctors and patients.
  - Insurance assignment, lifecycle management, and patient decoupling.
  - Atomicity guaranteed using Spring's `@Transactional`.
- **Database Seeding**:
  - Automated sample data loading via `data.sql` during startup.

---

## 🛠️ Tech Stack

- **Java**: 21
- **Framework**: Spring Boot 3.5.3
- **ORM / Persistence**: Spring Data JPA, Hibernate
- **Database**: PostgreSQL
- **Boilerplate Reduction**: Project Lombok
- **Testing**: JUnit 5, Spring Boot Test
- **Build Tool**: Apache Maven

---

## 📁 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com
│   │       └── coding
│   │           └── springbootweb
│   │               ├── SpringBootWebApplication.java
│   │               ├── controller
│   │               │   └── PatientController.java
│   │               ├── dto
│   │               │   ├── BloodGroupStats.java
│   │               │   ├── CPatientInfo.java
│   │               │   └── IPatientInfo.java
│   │               ├── entity
│   │               │   ├── Appointment.java
│   │               │   ├── Department.java
│   │               │   ├── Doctor.java
│   │               │   ├── Insurance.java
│   │               │   ├── Patient.java
│   │               │   └── type
│   │               │       └── BloodGroupType.java
│   │               ├── exception
│   │               │   ├── GlobalExceptionHandler.java
│   │               │   └── ResourceNotFoundException.java
│   │               ├── repository
│   │               │   ├── AppointmentRepository.java
│   │               │   ├── DepartmentRepository.java
│   │               │   ├── DoctorRepository.java
│   │               │   ├── InsuranceRepository.java
│   │               │   └── PatientRepository.java
│   │               └── service
│   │                   ├── AppointmentService.java
│   │                   ├── InsuranceService.java
│   │                   └── PatientService.java
│   └── resources
│       ├── application.properties
│       └── data.sql
└── test
    └── java
        └── com
            └── coding
                └── springbootweb
                    ├── SpringBootWebApplicationTests.java
                    ├── InsuranceTests.java
                    └── PatientServiceTest.java
```

---

## 📡 REST API Endpoints

### Patient Endpoints (`/api/v1/patients`)

| Method | Endpoint | Description | Status Code |
|---|---|---|---|
| `GET` | `/api/v1/patients` | Retrieve all patients | `200 OK` |
| `GET` | `/api/v1/patients/{id}` | Retrieve patient by ID | `200 OK` / `404 Not Found` |
| `GET` | `/api/v1/patients/info` | Retrieve lightweight patient projection (ID & Name) | `200 OK` |
| `GET` | `/api/v1/patients/blood-group-stats` | Retrieve aggregate count per blood group | `200 OK` |
| `POST` | `/api/v1/patients` | Create a new patient record | `201 Created` |
| `DELETE` | `/api/v1/patients/{id}` | Delete a patient by ID | `204 No Content` / `404 Not Found` |

#### Sample Request: Create Patient
```bash
curl -X POST http://localhost:8080/api/v1/patients \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Nikita Shrotriya",
    "gender": "FEMALE",
    "birthDate": "1998-05-10",
    "email": "nikita@example.com",
    "bloodGroup": "O_POSITIVE"
  }'
```

---

## ⚙️ Configuration & Setup

### 1. Prerequisites
- **JDK 21** or later installed.
- **PostgreSQL** running locally on port `5432`.
- **Maven** 3.9+ (or use the included `./mvnw`).

### 2. Configure Database
Create a database in PostgreSQL:
```sql
CREATE DATABASE "hospitalDB";
```

Update your credentials in [src/main/resources/application.properties](src/main/resources/application.properties):
```properties
spring.application.name=springbootweb

spring.datasource.url=jdbc:postgresql://localhost:5432/hospitalDB
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password

spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true
spring.jpa.defer-datasource-initialization=true
spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:data.sql
```

---

## 🏃 Running the Application

### Using Maven Wrapper
```bash
./mvnw clean spring-boot:run
```

### Build JAR
```bash
./mvnw clean package
java -jar target/springbootweb-0.0.1-SNAPSHOT.jar
```

### Running Tests
```bash
./mvnw test
```

---

## 👤 Author

- **Nikita**
