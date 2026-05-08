# Credit Card Management System

A Java-based console application built using **Spring Framework**, **Hibernate ORM**, and **MySQL** for managing customers, credit cards, transactions, bills, and payments.

This project demonstrates:

* Spring Core configuration using XML
* Hibernate ORM integration
* CRUD operations using DAO pattern
* MySQL database connectivity
* Console-based menu-driven application
* Entity relationship management

---

# Features

## Customer Management

* Register new customers
* Store customer details
* Manage customer records in MySQL

## Credit Card Management

* Apply for credit cards
* Auto-generate card numbers
* Track available credit limit
* View card details

## Transaction Management

* Perform transactions using credit cards
* Validate available credit limit
* Store transaction history
* View all card transactions

## Billing System

* Generate bills for credit cards
* Maintain bill records with due dates

## Payment System

* Pay generated bills
* Restore available credit limit after payment
* Store payment records

---

# Tech Stack

| Technology       | Purpose                                |
| ---------------- | -------------------------------------- |
| Java             | Core programming language              |
| Spring Framework | Dependency Injection & Bean Management |
| Hibernate ORM    | Database ORM layer                     |
| MySQL            | Relational Database                    |
| Maven            | Dependency Management                  |
| Lombok           | Reduce boilerplate code                |

---

# Project Structure

```text
CreditCardManagementSystem/
│
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── com/orm/
│   │   │   │   ├── App.java
│   │   │   │   ├── dao/
│   │   │   │   └── entity/
│   │   │   └── config.xml
│   │   
│   └── test/
│       └── java/
│
└── target/
```

---

# Database Configuration

The application uses MySQL database.

## Create Database

```sql
CREATE DATABASE creditcard_db;
```

---

## Update MySQL Credentials

Open:

```text
src/main/java/config.xml
```

Update the following properties:

```xml
<property name="url" value="jdbc:mysql://localhost:3306/creditcard_db"/>
<property name="username" value="root"/>
<property name="password" value="root"/>
```

Replace with your MySQL username and password.

---

# Maven Dependencies

Main dependencies used:

* Spring Core
* Spring Context
* Spring ORM
* Hibernate Core
* MySQL Connector
* Hibernate Validator
* Lombok
* JUnit

All dependencies are already configured in `pom.xml`.

---

# How to Run the Project

## Prerequisites

Make sure the following are installed:

* Java 8 or higher
* Maven
* MySQL Server
* Eclipse/IntelliJ IDEA (optional)

---

## Clone the Repository

```bash
git clone <repository-url>
```

---

## Import as Maven Project

### Eclipse

1. Open Eclipse
2. File → Import
3. Existing Maven Projects
4. Select project folder
5. Finish

### IntelliJ IDEA

1. Open IntelliJ
2. Open Project
3. Select project folder
4. Import Maven dependencies

---

## Build the Project

```bash
mvn clean install
```

---

## Run the Application

Run:

```text
com.orm.App
```

Or use Maven:

```bash
mvn exec:java
```

---

# Application Menu

```text
===== CREDIT CARD MANAGEMENT SYSTEM =====
1. Register Customer
2. Apply for Credit Card
3. View Credit Card Details
4. Make Transaction
5. View Transactions
6. Generate Bill
7. Pay Bill
8. Exit
```

---

# Core Entities

## Customer

Stores:

* Customer ID
* Name
* Email
* Mobile
* Address

## CreditCard

Stores:

* Card ID
* Card Number
* Credit Limit
* Available Limit
* Customer ID

## Transaction

Stores:

* Transaction ID
* Card ID
* Amount
* Merchant
* Transaction Date

## Bill

Stores:

* Bill ID
* Card ID
* Total Amount
* Bill Date
* Due Date

## Payment

Stores:

* Payment ID
* Bill ID
* Amount
* Payment Date

---

# DAO Classes

The project follows DAO (Data Access Object) architecture.

| DAO Class      | Responsibility         |
| -------------- | ---------------------- |
| CustomerDao    | Customer operations    |
| CreditCardDao  | Credit card operations |
| TransactionDao | Transaction operations |
| BillDao        | Bill operations        |
| PaymentDao     | Payment operations     |

---

# Hibernate Configuration

Hibernate is configured using Spring XML configuration.

Main configurations include:

* MySQL dialect
* Automatic schema update
* SessionFactory setup
* HibernateTemplate
* Transaction Manager

Configured in:

```text
src/main/java/config.xml
```

---

# Sample Workflow

## 1. Register Customer

User enters:

* Name
* Email
* Mobile
* Address

## 2. Apply for Credit Card

User provides:

* Customer ID
* Credit Limit

Application:

* Generates card number automatically
* Creates card record

## 3. Make Transaction

User enters:

* Card ID
* Transaction amount
* Merchant name

Application:

* Checks available limit
* Saves transaction
* Updates remaining limit

## 4. Generate Bill

User enters:

* Card ID
* Bill amount

## 5. Pay Bill

User enters:

* Bill ID
* Payment amount

Application:

* Stores payment
* Restores available limit

---

# Future Improvements

Possible enhancements:

* Spring Boot migration
* REST API support
* JWT authentication
* Customer login system
* Email notifications
* Monthly billing automation
* Credit score management
* Transaction filtering
* Admin dashboard
* Unit and integration tests
* Docker support
* Logging framework integration

---

# Learning Outcomes

This project is useful for learning:

* Spring Framework basics
* Hibernate ORM mapping
* Dependency Injection
* DAO Pattern
* Maven project management
* MySQL integration
* Console-based application development

---

# Author

Developed as a Java ORM/Spring/Hibernate practice project.

---

# License

This project is open-source and available for educational purposes.
