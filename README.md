# Matiya Student Management System

A responsive student-record management web application built with **Java 17, Spring Boot 3.5, Spring MVC, Thymeleaf, Spring Data JPA, Spring Security and PostgreSQL**. H2 is included for local development.

## Features
- Secure administrator sign-in and sign-out
- Dashboard with total, active and displayed student counts
- Add, view, search, edit and delete student records
- Search by first name, last name, email address or course
- Form validation and duplicate-email protection
- Responsive layout for desktop and mobile
- CSRF protection on forms through Spring Security
- PostgreSQL support for hosted deployment
- H2 file database for local development

## Requirements
- Java 17
- Maven 3.6.3 or later
- Internet connection for the first Maven build

## Run locally in Visual Studio Code
1. Extract the ZIP file.
2. Open the `matiya-student-management-system` folder in VS Code (the folder containing `pom.xml`).
3. Install the **Extension Pack for Java** if it is not already installed.
4. Make sure VS Code is using JDK 17.
5. Open `StudentManagementApplication.java` and select **Run** above the `main` method, or run `mvn spring-boot:run` in the terminal.
6. Wait for the application to start, then open `http://localhost:8080`.

### Local administrator login
- Username: `admin`
- Password: `ChangeMe123!`

**Change this password before sharing the application or deploying it.** You can override the local credentials with `APP_ADMIN_USERNAME` and `APP_ADMIN_PASSWORD` environment variables.

### Run from a terminal
```bash
mvn spring-boot:run
```

Build an executable JAR:
```bash
mvn clean package
java -jar target/matiya-student-management-system-1.0.0.jar
```

Local student data is stored in `./data/matiya_students`. Keep this folder if you want to retain the local database.

## Deploy online using Render + PostgreSQL

The project includes a `Dockerfile` for deployment on Render.

1. Push this project to a GitHub repository.
2. Create a PostgreSQL database in Render.
3. Create a new **Web Service** in Render and connect the GitHub repository.
4. Choose **Docker** as the runtime/environment so Render builds the included `Dockerfile`.
5. Add these environment variables to the web service:

| Variable | Value |
|---|---|
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `APP_ADMIN_USERNAME` | Your chosen administrator username |
| `APP_ADMIN_PASSWORD` | A long, unique password |
| `DB_HOST` | Internal hostname shown in your Render database details |
| `DB_PORT` | Database port shown by Render (usually `5432`) |
| `DB_NAME` | Database name shown by Render |
| `DB_USERNAME` | Database username shown by Render |
| `DB_PASSWORD` | Database password shown by Render |

Use the database's **internal** connection details when the web service and database are in the same Render region. Do not put database credentials in source code or commit them to GitHub.

6. Deploy the service. Render will build the Docker image and start the Spring Boot application. Open the `onrender.com` URL provided by Render and sign in with the administrator credentials you configured.

### Important hosting and privacy notes
- A free Render web service may sleep when idle. Free PostgreSQL availability, expiry and storage limits can change; check Render's current plan details before using it for persistent records. Use a suitable paid database plan for ongoing real data.
- This application currently has one administrator account configured through environment variables. It does not yet provide public registration, multiple staff accounts, role management, password reset or audit history.
- Use fictional student data while testing. Before handling real student personal information, review applicable privacy requirements (including POPIA in South Africa), configure backups, restrict administrator access and establish a data-retention policy.
- Hibernate is configured with `ddl-auto=update` for this learning project. For a larger production system, introduce database migration tooling such as Flyway and test migrations/backups.

## Main project structure
```text
src/main/java/za/co/studentmanagement/
  StudentManagementApplication.java
  config/SecurityConfig.java
  controller/LoginController.java
  controller/StudentController.java
  model/Student.java
  repository/StudentRepository.java
  service/StudentService.java
src/main/resources/
  application.properties
  application-local.properties
  application-prod.properties
  templates/login.html
  templates/students/list.html
  templates/students/form.html
  static/css/style.css
Dockerfile
```
