# Employee Directory Management System

## Overview
This is a Spring Boot JDBC Template application that implements an **Employee Directory Management System** using MVC architecture with MySQL database.

## Technology Stack
- **Framework**: Spring Boot 3.4.4
- **Architecture**: MVC (Model-View-Controller)
- **Data Access**: Spring JDBC Template
- **Database**: MySQL
- **Java Version**: 17
- **Build Tool**: Maven

## Database Schema

### Employee Table
```sql
CREATE TABLE IF NOT EXISTS employee (
    emp_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    emp_name  VARCHAR(255) NOT NULL,
    emp_email VARCHAR(255) NOT NULL UNIQUE,
    emp_phone VARCHAR(20),
    emp_salary DECIMAL(10, 2) NOT NULL
);
```

**Columns:**
- `emp_id` - Unique employee ID (auto-generated)
- `emp_name` - Employee's full name
- `emp_email` - Employee's email (unique constraint)
- `emp_phone` - Employee's phone number
- `emp_salary` - Employee's salary

## Project Structure

```
src/main/java/com/example/demo/
├── DemoApplication.java                 # Entry point
├── controller/
│   └── EmployeeController.java         # REST endpoints
├── service/
│   ├── EmployeeService.java            # Service interface
│   └── EmployeeServiceImpl.java         # Service implementation
├── repository/
│   ├── EmployeeRepository.java         # Repository interface
│   └── JdbcEmployeeRepository.java     # JDBC implementation
└── model/
    └── Employee.java                    # Employee record model

src/main/resources/
├── application.properties               # Database configuration
├── schema.sql                           # Database schema
└── data.sql                             # Initial seed data
```

## REST API Endpoints

### 1. Get All Employees
**Endpoint:** `GET /employees`

**Description:** Retrieve a list of all employees from the database.

**Response:**
```json
[
  {
    "empId": 1,
    "empName": "Amaan Khan",
    "empEmail": "amaan@example.com",
    "empPhone": "9876543210",
    "empSalary": 75000.0
  }
]
```

### 2. Get Employee by ID
**Endpoint:** `GET /employee/{empId}`

**Description:** Search for and retrieve a specific employee by their ID.

**Example:** `GET /employee/1`

**Response:**
```json
{
  "empId": 1,
  "empName": "Amaan Khan",
  "empEmail": "amaan@example.com",
  "empPhone": "9876543210",
  "empSalary": 75000.0
}
```

### 3. Add New Employee
**Endpoint:** `POST /employee`

**Description:** Add a new employee to the directory.

**Request Body:**
```json
{
  "empName": "John Doe",
  "empEmail": "john@example.com",
  "empPhone": "9876543213",
  "empSalary": 90000
}
```

**Response:**
```json
{
  "empId": 4,
  "empName": "John Doe",
  "empEmail": "john@example.com",
  "empPhone": "9876543213",
  "empSalary": 90000.0
}
```

### 4. Update Employee Details
**Endpoint:** `PUT /employee/{empId}`

**Description:** Update an existing employee's information.

**Example:** `PUT /employee/2`

**Request Body:**
```json
{
  "empName": "Priya Sharma Updated",
  "empEmail": "priya.updated@example.com",
  "empPhone": "9876543214",
  "empSalary": 70000
}
```

**Response:**
```json
{
  "empId": 2,
  "empName": "Priya Sharma Updated",
  "empEmail": "priya.updated@example.com",
  "empPhone": "9876543214",
  "empSalary": 70000.0
}
```

### 5. Delete Employee
**Endpoint:** `DELETE /employee/{empId}`

**Description:** Delete an employee from the directory.

**Example:** `DELETE /employee/3`

**Response:** `204 No Content` (success)

## How to Run

### Prerequisites
- Java 17 installed
- MySQL server running
- Database `productdb` created

### Steps

1. **Start the Application**
```bash
cd C:\Users\Administrator\Downloads\Spring-Boot-Backend-jdbc\Spring-Boot-Backend-jdbc
.\mvnw.cmd spring-boot:run
```

2. **Access the API**
- Base URL: `http://localhost:8080`
- All endpoints are accessible via HTTP requests

### Build the Project
```bash
.\mvnw.cmd clean package
```

### Run Tests
```bash
.\mvnw.cmd test
```

## Testing with PowerShell

### Get All Employees
```powershell
Invoke-RestMethod http://localhost:8080/employees
```

### Get Specific Employee
```powershell
Invoke-RestMethod http://localhost:8080/employee/1
```

### Add New Employee
```powershell
$newEmployee = @{
    empName = "Jane Smith"
    empEmail = "jane@example.com"
    empPhone = "9876543215"
    empSalary = 85000
} | ConvertTo-Json

Invoke-RestMethod -Uri http://localhost:8080/employee -Method POST -ContentType 'application/json' -Body $newEmployee
```

### Update Employee
```powershell
$updateEmployee = @{
    empName = "Jane Smith Updated"
    empEmail = "jane.updated@example.com"
    empPhone = "9876543216"
    empSalary = 88000
} | ConvertTo-Json

Invoke-RestMethod -Uri http://localhost:8080/employee/4 -Method PUT -ContentType 'application/json' -Body $updateEmployee
```

### Delete Employee
```powershell
Invoke-RestMethod -Uri http://localhost:8080/employee/4 -Method DELETE
```

## Database Configuration

The database connection is configured in `src/main/resources/application.properties`:

```properties
# MySQL datasource
spring.datasource.url=jdbc:mysql://localhost:3306/productdb?allowPublicKeyRetrieval=true&useSSL=false
spring.datasource.username=root
spring.datasource.password=n3u3da!
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Run schema.sql and data.sql on startup
spring.sql.init.mode=always
```

## Features

✅ **Create** - Add new employees to the directory  
✅ **Read** - View all employees or search by employee ID  
✅ **Update** - Modify employee details  
✅ **Delete** - Remove employees from the directory  
✅ **JDBC Template** - Direct SQL execution with Spring JDBC  
✅ **MVC Architecture** - Clean separation of concerns  
✅ **MySQL Integration** - Persistent data storage  
✅ **Auto Schema Creation** - Automatic database table creation on startup  

## Sample Data

Three employees are seeded on application startup:
1. **Amaan Khan** - amaan@example.com - ₹75,000
2. **Priya Sharma** - priya@example.com - ₹65,000
3. **Rajesh Patel** - rajesh@example.com - ₹80,000

## Port Configuration

The application runs on **port 8080** by default.

## Notes

- Employee emails must be unique
- All fields except phone are required
- Salary is stored as DECIMAL(10, 2)
- Deleting a non-existent employee will return a 404 error
- Email uniqueness is enforced at the database level

## Future Enhancements

- Department and designation fields
- Employee search by name or email
- Salary range filtering
- Pagination for large employee lists
- Role-based access control
- Employee leave management
- Performance review tracking

