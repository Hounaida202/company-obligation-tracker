# Company Obligation Tracker (COT)

A company obligation management system built with a secure, scalable, and well-structured architecture. This project aims to automate the tracking of financial and contractual obligations while also providing employee and HR management features.

---

## Overview

**Company Obligation Tracker** is a web application developed using **Spring Boot 3**. It helps organizations manage, track, and review their obligations towards third parties, employees, and other organizations from one central system.

The project follows a modular architecture and uses modern technologies to make the application easier to maintain, secure, and extend.

---

## Main Features

### 1. Obligation Management
- Manage the complete obligation lifecycle: creation, tracking, payment, and closure.
- Organize obligations by category and priority.
- Track payment statuses.

### 2. Employee and Leave Management
- Manage employees and their professional information.
- Track employee absences and their impact on salary-related obligations.
- Organize employees by job category.

### 3. Monitoring and Notifications
- Automatic alerts to help prevent missed deadlines.
- Dashboard with key performance indicators (KPIs).
- Notifications based on the importance and urgency of deadlines.

### 4. Security and Audit
- Authentication and authorization using **Spring Security**.
- Secure data access using **JSON Web Tokens (JWT)**.
- An **Activity History** module to track and record user actions.

---

## Technology Stack

| Component | Technology |
| :--- | :--- |
| **Programming Language** | Java 17 |
| **Main Framework** | Spring Boot 3.2.3 |
| **Security** | Spring Security & JJWT (0.12.5) |
| **Data Persistence** | Spring Data JPA / Hibernate |
| **Database** | PostgreSQL |
| **Object Mapping** | MapStruct 1.5.5 |
| **Code Simplification** | Lombok |
| **Data Validation** | Bean Validation (Hibernate Validator) |
| **Testing** | JUnit 5 & Mockito |

---

## Installation and Setup

### Requirements
- Java JDK 17 or higher.
- Maven 3.8 or higher.
- PostgreSQL 14 or higher.

### How to Run the Project

1. **Clone the repository:**
   ```bash
   git clone [repository-url]
   cd company-obligation-tracker/cot
   ```

2. **Configure the database:**

   Open `src/main/resources/application.properties` and update your PostgreSQL connection details:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/database_name
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build the project:**
   ```bash
   mvn clean install
   ```

4. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

---

## Testing

The project includes unit and integration tests to help ensure code quality and reliability.

- **JUnit 5** is used to write and run tests.
- **Mockito** is used to mock dependencies and test services independently.

To run the tests:

```bash
mvn test
```

