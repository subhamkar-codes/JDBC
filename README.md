# JDBC Student Management Demo

![Java](https://img.shields.io/badge/Java-JDK%2027-orange?logo=openjdk)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?logo=mysql)
![Maven](https://img.shields.io/badge/Maven-Build-red?logo=apachemaven)

A Java console application built while learning **JDBC (Java Database Connectivity)**. It connects to a **MySQL** database and performs full **CRUD** (Create, Read, Update, Delete) operations on student records using `PreparedStatement`.

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Concepts Practiced](#concepts-practiced)
- [Notes](#notes)
- [Author](#author)

## Features

| Operation | Method | Description |
| :--- | :--- | :--- |
| **Create** | `createStudent(Student)` | Inserts a new student (`name`, `email`, `age`). |
| **Read** | `getStudent()` / `getStudentById(Long)` | Fetches all students, or one student by `id`. |
| **Update** | `updateStudent(Student, Long)` | Updates a student's details by `id`. |
| **Delete** | `deleteStudent(Long)` | Removes a student by `id`. |

All queries use `PreparedStatement` with parameterized inputs, which protects against SQL injection.

## Tech Stack

- **Language:** Java (JDK 27)
- **Database:** MySQL, via `mysql-connector-j`
- **Build tool:** Apache Maven

## Prerequisites

- JDK installed and configured
- MySQL Server running locally
- Maven (or an IDE with Maven support, such as IntelliJ IDEA)

## Project Structure

```text
JDBCdemo/
├── pom.xml
└── src/main/java/in/strikes/
    ├── JDBCConnection.java          # Entry point, runs the CRUD operations
    ├── model/
    │   └── Student.java             # Student entity (POJO)
    └── repository/
        └── StudentRepository.java   # Database connection and JDBC queries
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/subhamkar-codes/JDBC.git
cd JDBC
```

### 2. Create the database and table

Run this in MySQL Workbench or any MySQL client:

```sql
CREATE DATABASE jdbc_demo;
USE jdbc_demo;

CREATE TABLE students (
    id    BIGINT PRIMARY KEY AUTO_INCREMENT,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    age   INT NOT NULL
);
```

### 3. Configure your credentials

In `src/main/java/in/strikes/repository/StudentRepository.java`, replace the placeholders with your local MySQL details:

```java
String url = "jdbc:mysql://localhost:3306/jdbc_demo";
String username = "your_mysql_username";
String password = "your_mysql_password";
```

### 4. Build and run

1. Open the project in IntelliJ IDEA (or any Maven-supported IDE).
2. Let Maven download the dependencies from `pom.xml`.
3. Open `JDBCConnection.java`, uncomment the operation you want to test, and run `main()`.

## Usage

```java
StudentRepository studentRepository = new StudentRepository();

// Create a student
studentRepository.createStudent(new Student("Rohan", "rohan@gmail.com", 21));

// Update the student with ID 2
studentRepository.updateStudent(new Student("Rohit Negi", "rohit@gmail.com", 26), 2L);

// Fetch one student by ID
studentRepository.getStudentById(2L);

// Fetch all students
studentRepository.getStudent();

// Delete the student with ID 4
studentRepository.deleteStudent(4L);
```

## Concepts Practiced

- Connecting a Java application to MySQL with JDBC
- CRUD operations with `PreparedStatement`
- Preventing SQL injection with parameterized queries
- Separating the model (`Student`) from the database logic (`StudentRepository`)
- Managing dependencies with Maven

## Notes

- Never commit your real database username or password. Keep the placeholders in the repository.
- `email` is `UNIQUE`, so inserting a duplicate email throws an error.
- Update, fetch-by-ID and delete only affect rows that exist, so create the matching records first.

## Author

**Subham** · [GitHub](https://github.com/subhamkar-codes)
