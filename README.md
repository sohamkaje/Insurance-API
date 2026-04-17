# Insurance API - Spring Boot Project

A RESTful API for managing insurance policies built with Spring Boot, Maven, and H2 database.

## 🚀 Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA** - Database operations
- **Spring Web** - REST API endpoints
- **H2 Database** - In-memory database
- **Maven** - Build tool
- **Bean Validation** - Input validation

## 📋 Features

- Complete CRUD operations for insurance policies
- Multiple policy types (Auto, Home, Health, Life, Business)
- Policy status management (Active, Expired, Cancelled, Suspended)
- Input validation with custom error handling
- Search by policy number, holder name, type, and status
- In-memory H2 database with sample data
- RESTful API design with proper HTTP status codes

## 🛠️ Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## 📦 Installation & Running

1. **Navigate to the project directory:**
   ```bash
   cd insurance-api
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

   Or run the compiled JAR:
   ```bash
   java -jar target/insurance-api-1.0.0.jar
   ```

4. **Access the API:**
   - Base URL: `http://localhost:8080/api/policies`
   - H2 Console: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:insurancedb`
     - Username: `sa`
     - Password: (leave empty)

## 📚 API Endpoints

### Get All Policies
```http
GET /api/policies
```

### Get Policy by ID
```http
GET /api/policies/{id}
```

### Get Policy by Policy Number
```http
GET /api/policies/number/{policyNumber}
```

### Get Policies by Holder Name
```http
GET /api/policies/holder/{policyholderName}
```

### Get Policies by Type
```http
GET /api/policies/type/{type}
```
Policy Types: `AUTO`, `HOME`, `HEALTH`, `LIFE`, `BUSINESS`

### Get Policies by Status
```http
GET /api/policies/status/{status}
```
Policy Statuses: `ACTIVE`, `EXPIRED`, `CANCELLED`, `SUSPENDED`

### Create New Policy
```http
POST /api/policies
Content-Type: application/json

{
  "policyNumber": "AUTO-2024-006",
  "policyholderName": "Alice Johnson",
  "type": "AUTO",
  "premiumAmount": 1500.00,
  "coverageAmount": 75000.00,
  "startDate": "2024-01-01",
  "endDate": "2025-01-01",
  "status": "ACTIVE"
}
```

### Update Policy
```http
PUT /api/policies/{id}
Content-Type: application/json

{
  "policyholderName": "Alice Johnson Updated",
  "type": "AUTO",
  "premiumAmount": 1600.00,
  "coverageAmount": 80000.00,
  "startDate": "2024-01-01",
  "endDate": "2025-01-01",
  "status": "ACTIVE"
}
```

### Cancel Policy
```http
PATCH /api/policies/{id}/cancel
```

### Delete Policy
```http
DELETE /api/policies/{id}
```

## 🧪 Testing the API

### Using cURL

**Get all policies:**
```bash
curl http://localhost:8080/api/policies
```

**Create a new policy:**
```bash
curl -X POST http://localhost:8080/api/policies \
  -H "Content-Type: application/json" \
  -d '{
    "policyNumber": "AUTO-2024-007",
    "policyholderName": "Test User",
    "type": "AUTO",
    "premiumAmount": 1000,
    "coverageAmount": 50000,
    "startDate": "2024-01-01",
    "endDate": "2025-01-01",
    "status": "ACTIVE"
  }'
```

**Get policy by ID:**
```bash
curl http://localhost:8080/api/policies/1
```

**Cancel a policy:**
```bash
curl -X PATCH http://localhost:8080/api/policies/1/cancel
```

**Delete a policy:**
```bash
curl -X DELETE http://localhost:8080/api/policies/1
```

## 🏗️ Project Structure

```
insurance-api/
├── src/
│   ├── main/
│   │   ├── java/com/insurance/
│   │   │   ├── InsuranceApiApplication.java      # Main application class
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java          # Sample data loader
│   │   │   ├── controller/
│   │   │   │   └── PolicyController.java         # REST endpoints
│   │   │   ├── model/
│   │   │   │   ├── Policy.java                   # Entity class
│   │   │   │   ├── PolicyType.java               # Enum
│   │   │   │   └── PolicyStatus.java             # Enum
│   │   │   ├── repository/
│   │   │   │   └── PolicyRepository.java         # JPA repository
│   │   │   ├── service/
│   │   │   │   └── PolicyService.java            # Business logic
│   │   │   └── exception/
│   │   │       ├── GlobalExceptionHandler.java   # Exception handling
│   │   │       ├── PolicyNotFoundException.java
│   │   │       ├── DuplicatePolicyException.java
│   │   │       └── ErrorResponse.java
│   │   └── resources/
│   │       └── application.properties             # Configuration
│   └── test/
└── pom.xml                                         # Maven configuration
```

## 🎯 Key Spring Boot Concepts Demonstrated

1. **Dependency Injection** - Constructor-based injection in controllers and services
2. **Spring Data JPA** - Repository pattern with custom queries
3. **REST Controllers** - `@RestController`, `@RequestMapping`, HTTP methods
4. **Bean Validation** - `@Valid`, `@NotNull`, `@NotBlank` annotations
5. **Exception Handling** - Global exception handler with `@ControllerAdvice`
6. **Entity Mapping** - JPA entities with relationships and enums
7. **Service Layer** - Business logic separation with `@Service`
8. **Transaction Management** - `@Transactional` annotation
9. **Configuration** - `application.properties` and `@Configuration` beans
10. **CommandLineRunner** - Database initialization on startup

## 💡 Interview Discussion Points

- **Why Spring Boot?** Convention over configuration, embedded server, auto-configuration
- **Layered Architecture:** Controller → Service → Repository pattern
- **REST Best Practices:** Proper HTTP methods, status codes, resource naming
- **Exception Handling:** Centralized with `@ControllerAdvice`
- **Validation:** Bean validation at controller level
- **Database:** JPA/Hibernate ORM with repository abstraction
- **Dependency Injection:** Loose coupling through constructor injection

## 🔄 Sample Data

The application comes pre-loaded with 5 sample policies:
1. Auto Insurance - John Smith
2. Home Insurance - Jane Doe
3. Health Insurance - John Smith
4. Life Insurance - Robert Johnson
5. Business Insurance - Tech Solutions Inc

## 📝 License

This project is created for educational and portfolio purposes.
