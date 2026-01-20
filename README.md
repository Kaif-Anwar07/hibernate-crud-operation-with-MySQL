# Hibernate CRUD Operation with MySQL

This project is a Java-based application that demonstrates
basic **CRUD operations (Create, Read, Update, Delete)**
using **Hibernate ORM** and **MySQL** database.

The purpose of this project is to understand how Hibernate
simplifies database operations by removing manual JDBC code.

---

# Features

- Insert records into database using Hibernate
- Fetch data from database
- Update existing records
- Delete records
- Uses Hibernate ORM framework
- MySQL database integration

---

# Technologies Used

- Java
- Hibernate
- MySQL
- Maven
- Eclipse IDE

---

# Project Structure
src/
└── com.hibernate_crud_operation
├── entity
│ └── Employee.java
├── dao
│ └── EmployeeDAO.java
├── util
│ └── HibernateUtil.java
└── controller
└── EmployeeController.java

resources/
└── hibernate.cfg.xml

pom.xml

---

# How It Works

1. Hibernate configuration is loaded from `hibernate.cfg.xml`
2. SessionFactory is created
3. Hibernate Session is opened
4. CRUD operations are performed using Hibernate APIs
5. Data is stored and retrieved from MySQL database

---

# How To Run the Project

1. Clone the repository:  https://github.com/Kaif-Anwar07/hibernate-crud-operation-with-mysql.git

2. Import the project into **Eclipse** as a Maven project

3. Create a MySQL database

4. Update database username and password in:

5. Run the main controller class

---

# Learning Outcome

- Understanding Hibernate ORM
- Mapping Java classes with database tables
- Performing CRUD operations without JDBC boilerplate code
- Working with MySQL using Hibernate

---

# Author

**Kaif Anwar**  
Java Backend Developer | Hibernate | MySQL | Spring Boot Learner

