# Introduction
Name: Faqeer Bilal Ahmed
CMS ID: 023-25-0030
Department: BS-II CS
Section: D
Instructor: Sir Saif Hassan
project: Library Management System

## GitHub Repository

https://github.com/faqeerbilalahmed/Library-Management-System


## Video Demo

https://youtu.be/iKxFuIlgYKw




# Library Management System

A console-based Java OOP project with MySQL database integration for managing books and students in a library.



## Project Description

This project is a console-based Library Management System developed in Java using Object-Oriented Programming (OOP) concepts and MySQL database integration.

The system allows librarians to manage books and students efficiently through a simple console menu. Users can add books, add students, issue books, return books, search books, and view records.

The project also uses JDBC (Java Database Connectivity) to connect Java with MySQL for permanent data storage.



## Features

- Add new books
- Remove books
- Search books by ID or title
- View all books
- Add students/users
- View all students
- Issue books
- Return books
- MySQL database integration
- Persistent data storage
- Exception handling for invalid input



## OOP Concepts Used

### Classes and Objects
The project uses multiple classes such as Book, Student, Library, and DatabaseHandler.

### Encapsulation
Private data members are accessed using getters and setters.

### Inheritance
The Student class inherits from the Person class.

### Polymorphism
Method overriding is used in the project for customized behavior.

### Exception Handling
Try-catch blocks are used to handle invalid inputs and database errors.

### Collections
ArrayList is used to store books and students during program execution.



## Database Setup

### Database Name
library_db

### Tables Used
- books
- students

### Technologies Used
- Java
- MySQL
- JDBC Connector

### MySQL Default Port
3306



## How to Run the Project

### Step 1: Open project folder in terminal

### Step 2: Compile the Java files

```bash
javac -cp ".;mysql-connector-j-9.7.0.jar" *.java
```

#### Step 3: Run the java files
```bash
java -cp ".;mysql-connector-j-9.7.0.jar" Main
```

# Project Purpose
The purpose of this project is to apply Object-Oriented Programming concepts in a real-world application and integrate Java with MySQL database using JDBC.

This project was developed as a semester project for learning and practicing Java OOP concepts, database connectivity, and console-based application development.
