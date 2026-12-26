# Employee Access Management System

A Spring Boot REST API for managing employees, RFID cards, and access permissions to secure zones. Built to demonstrate backend development, relational data modeling, and clean separation of application layers.

## Overview

The system models a workplace access-control workflow:

- Register an employee together with an RFID card.
- Create secure zones with required clearance levels.
- Grant an employee access to an existing secure zone.
- Remove an employee and clean up their associated RFID card and zone mappings.


## Tech Stack

- **Java 17**
- **Spring Boot** for REST API development
- **Spring Web** for HTTP endpoints
- **Spring Data JPA / Jakarta Persistence** for ORM and repositories
- **Lombok** for reducing entity boilerplate
- **Maven** for project builds and dependency management
- **Relational database** configured through the application's Spring datasource settings

## Key Features

- Employee creation with an associated RFID card
- Secure-zone creation with a name and clearance level
- Many-to-many employee-to-zone access assignments
- Cascading persistence and deletion for employee RFID cards
- Orphan removal when an RFID card is detached from an employee
- Repository-based persistence and constructor-based dependency injection

## Architecture

```text
HTTP Client / Frontend
         |
         v
  AccessController
         |
         v
    AccessService
         |
         v
EmployeeRepository / SecureZoneRepository
         |
         v
    JPA / Database
```

- **Controller:** Handles requests and responses.
- **Service:** Coordinates employee and zone operations.
- **Repository:** Performs persistence operations through Spring Data JPA.
- **Model:** Defines entities and their relationships.

## Data Model

### Employee and RFID Card: One-to-One

Each `Employee` has a reference to one `RfidCard` through the `rfid_card_id` foreign key. The mapping uses `CascadeType.ALL` and `orphanRemoval = true`, so saving or deleting an employee also manages the associated card.

### Employee and Secure Zone: Many-to-Many

An employee can be assigned multiple zones, and a zone can be shared by multiple employees. The `employee_zones` join table stores `employee_id` and `zone_id` references. Shared zone records are not deleted when an employee is removed.

## REST API

Base path: `/api`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/employees` | Create an employee and attached RFID card |
| `POST` | `/zones` | Create a secure zone |
| `POST` | `/employees/{employeeId}/zones/{zoneId}` | Grant an employee access to a zone |
| `DELETE` | `/employees/{employeeId}` | Delete an employee and associated mappings |

### Example: Create Employee

`POST /api/employees`

```json
{
  "name": "Rahul",
  "department": "IT",
  "rfidCard": {
    "cardNumber": "RFID001",
    "issueDate": "2026-12-25"
  }
}
```

### Example: Create Secure Zone

`POST /api/zones`

```json
{
  "zoneName": "Server Room",
  "clearanceLevel": "HIGH"
}
```

### Example: Grant Access

`POST /api/employees/1/zones/2`

This associates an existing employee and zone in the `employee_zones` join table.

## Project Structure

```text
.
├── demo/                         # Spring Boot backend
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/example/demo/
│       │   ├── controller/        # AccessController
│       │   ├── service/           # AccessService
│       │   ├── repository/        # JPA repositories
│       │   └── model/             # Employee, RfidCard, SecureZone
│       └── resources/             # Application configuration
└── frontend/                     # Frontend files
```

## Getting Started

**Prerequisites:** JDK 17, Maven (or the included Maven wrapper if present), and the database required by your application configuration.

1. Clone or download the repository.
2. Configure the datasource in `demo/src/main/resources/application.properties` (or your project's equivalent configuration). **Do not commit real credentials.**
3. From the backend folder, run:

```bash
cd demo
mvn spring-boot:run
```

4. Send requests to `http://localhost:8080/api` if the application uses Spring Boot's default port. Adjust the URL if a different port is configured.

## Screenshots


### Employee and Zone Creation

![Screenshot1.png](screenshots/Screenshot1.png)

### Employee Access Management

![Screenshot2.png](screenshots/Screenshot2.png)


## Engineering Highlights

- **Relational modeling:** Explicit one-to-one and many-to-many mappings with foreign-key and join-table configuration.
- **Entity lifecycle management:** Cascade operations and orphan removal for dependent RFID cards.
- **Separation of concerns:** REST controllers delegate business operations to a service backed by repositories.
- **Dependency injection:** Constructor injection keeps dependencies explicit.

