PLACEMNET MANAGEMENT SYSTEM

A Spring Boot–based web application designed to manage and automate college placement activities.
This project models real-world placement workflows similar to systems used in universities and training institutions to manage students, companies, and job applications.

TECH STACK

Java
Spring Boot
Spring MVC
Spring Data JPA
REST APIs
Thymeleaf
MySQL
Maven
Git & GitHub

KEY FEATURES

Student registration and login
Admin login and management
Create and manage companies and job postings
Students can apply for jobs with resume upload
Track application status
CRUD operations for users, companies, and applications
Form-based authentication (without Spring Security)
Clean layered architecture (Controller, Service, Repository, Model)
Scalable design suitable for real-world deployment

APLLICATION FLOW

Student/Admin Registration → Login → View Companies → Apply for Jobs → Track Applications

API Endpoints

###  API Endpoints

| Method | Endpoint | Description |
|:--- |:--- |:--- |
| **POST** | `/signup` | Register a new user |
| **POST** | `/login` | User authentication/login |
| **GET** | `/companies` | View all registered companies |
| **POST** | `/companies` | Add a new company (Admin access required) |
| **GET** | `/applications` | View all jobs applied for by the student |
| **POST** | `/apply` | Submit an application for a job |
| **PUT** | `/profile` | Update personal user profile details |

HOW TO RUN

Clone the repository
Import as Existing Maven Project in Spring Tool Suite (STS)
Configure MySQL database in application.properties
Run the Spring Boot application
Access application at http://localhost:8087

LEARNING OUTCOMES

Built a full-stack Spring Boot application
Designed MVC-based layered architecture
Implemented CRUD operations using JPA and Hibernate
Handled form-based authentication and validations
Worked with MySQL database integration
Practiced Git-based version control and clean project structuring

Author
Harshitha  

