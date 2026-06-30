# SmartBank - Online Banking System

## Overview
SmartBank is a full-featured Spring Boot online banking web application with Admin, Customer, and Employee portals.

## Default Login Credentials

| Role     | Username   | Password     |
|----------|------------|--------------|
| Admin    | admin      | Admin@123    |
| Customer | customer1  | Customer@123 |
| Employee | employee1  | Employee@123 |

## Features

### Admin Portal (`/admin`)
- **Dashboard** – Stats: customers, accounts, transactions, loans
- **Customers** – Add, search, delete, KYC management
- **Accounts** – Open accounts, change status (Active/Frozen/Closed)
- **Transactions** – View all transactions
- **Loans** – Apply, approve, reject, activate loans
- **Cards** – Block/unblock cards
- **Employees** – Add, delete employees
- **Branches** – Add, delete branches

### Customer Portal (`/customer`)
- Dashboard with account overview
- View accounts and balances
- Fund transfers (NEFT/RTGS/IMPS/UPI)
- Loan applications
- Card management
- Beneficiary management
- Profile view

### Employee Portal (`/employee`)
- KYC verification
- Loan review

## Setup

### Requirements
- Java 17+
- Maven 3.8+
- MySQL 8+ (or use H2 for quick testing)

### MySQL Setup
1. Create database (auto-created if needed): `smartbank_db`
2. Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

### H2 In-Memory (No MySQL needed)
Run with H2 profile for instant testing:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```
Or:
```bash
java -jar target/smartbank-1.0.0.jar --spring.profiles.active=h2
```

### Build & Run
```bash
cd SmartBank
mvn clean package -DskipTests
java -jar target/smartbank-1.0.0.jar
```

Or run directly with Maven:
```bash
mvn spring-boot:run
```

Then open: **http://localhost:8080**

## Bug Fixes Applied
1. **Add Customer not working** – Fixed form validation, CSRF handling, and AuthService null checks
2. **Customer sections showing errors** – Fixed CustomerController to handle missing accounts gracefully
3. **Employee section errors** – Fixed EmployeeController with proper exception handling
4. **Dashboard redirect issues** – Fixed DashboardController role detection
5. **Loan application errors** – Removed conflicting @Valid annotations on DTOs
6. **Transfer form errors** – Fixed TransferDto binding
7. **All controllers** – Added comprehensive try/catch with user-friendly error messages
