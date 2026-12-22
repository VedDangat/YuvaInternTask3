# EDUSPHERE – Student Management Portal

A web-based Student Management Portal developed using Java, Spring Boot, Spring MVC, Thymeleaf and MySQL. EDUSPHERE helps administrators manage student records, courses and academic results through a clean and responsive interface.

## Project Overview

EDUSPHERE is designed to simplify academic record management by providing a centralized platform for managing student information, course details and examination results.

The project also includes a structured Testing and Quality Assurance phase to evaluate application functionality, reliability, security and maintainability.

## Key Features

### 1. Admin Authentication
- Secure administrator login.
- Password encryption using BCrypt.
- Protected application pages.
- Logout functionality.

### 2. Student Management
- Add new student records.
- View all registered students.
- Search students by name, email or phone.
- Update student information.
- Delete student records.
- Validate required fields and duplicate email addresses.

### 3. Course Management
- Add new courses.
- View available courses.
- Update course details.
- Delete courses.
- Validate duplicate course names and codes.

### 4. Result Management
- Add academic results for students.
- View and update results.
- Delete result records.
- Validate marks and total marks.
- Calculate grades based on configured grading rules.

### 5. Dashboard
- Display total students.
- Display total courses.
- Display total results and enrollments.
- Show academic performance statistics.
- Present grade and course-related analytics.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 26 | Core programming language |
| Spring Boot | Backend application framework |
| Spring MVC | Web request handling |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Relational database |
| Spring Security | Authentication and authorization |
| Thymeleaf | Server-side templates |
| HTML5 | Web page structure |
| CSS3 | Styling and responsive layout |
| JavaScript | Frontend interactions |
| Maven | Dependency and build management |
| JUnit 5 | Unit testing |
| Mockito | Mock-based testing |

## Project Structure

```text
yuainternataske3/
│
├── src/
│   └── main/
│       ├── java/com/yuva/studentportal/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── entity/
│       │   ├── repository/
│       │   ├── service/
│       │   └── YuvaInternTask3Application.java
│       │
│       └── resources/
│           ├── static/
│           │   ├── css/
│           │   ├── js/
│           │   └── images/
│           │
│           ├── templates/
│           │   ├── students/
│           │   ├── courses/
│           │   ├── results/
│           │   ├── login.html
│           │   └── dashboard.html
│           │
│           └── application.properties
│
├── pom.xml
└── README.md
```

## Database Configuration

Create the MySQL database:

```sql
CREATE DATABASE yuva_student_portal;
```

Configure your database credentials in:

`src/main/resources/application.properties`

```properties
spring.application.name=Yuva-Student-Management-Portal
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/yuva_student_portal
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.thymeleaf.cache=false
server.error.include-message=always
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Do not commit actual database credentials to GitHub.

## Installation and Execution

### Prerequisites

- Java JDK 26
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Maven

### Steps

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Open the project**

Open the project folder in IntelliJ IDEA.

**3. Configure MySQL**

Create the database and update the database credentials in `application.properties`.

**4. Build the project**

```bash
mvn clean install
```

**5. Run the application**

```bash
mvn spring-boot:run
```

Alternatively, run `YuvaInternTask3Application.java` from IntelliJ IDEA.

**6. Open the application**

```text
http://localhost:8080/
```

Login page:

```text
http://localhost:8080/login
```

## Administrator Login

For the locally initialized development account:

| Field | Value |
|---|---|
| Username | Admin |
| Password | Admin123 |

Change the default password before deployment. Do not use development credentials in production.

## Testing and Quality Assurance – Task 4

The existing EDUSPHERE application is evaluated through a structured testing process.

### Testing Types

1. **Unit Testing:** Tests individual service methods and business logic.
2. **Integration Testing:** Verifies communication between controllers, services, repositories and MySQL.
3. **System Testing:** Tests complete application workflows.
4. **User Acceptance Testing:** Evaluates whether the portal meets administrator requirements.
5. **Functional Testing:** Checks student, course, result and authentication features.
6. **Negative and Boundary Testing:** Checks invalid inputs, missing values and edge cases.
7. **Security Testing:** Checks authentication, protected routes and password handling.
8. **Usability Testing:** Evaluates navigation, forms and responsive layout.
9. **Performance Testing:** Evaluates response time and application behaviour under representative workloads.
10. **Regression Testing:** Ensures existing features continue working after code changes.

### Test Documentation

The Testing and Quality Assurance report covers:

- Test plan and test objectives.
- Test case design and execution.
- Test case life cycle.
- Unit and integration test scenarios.
- Functional and negative test cases.
- System and UAT scenarios.
- Defect life cycle and severity classification.
- Debugging and code review practices.
- Test execution summary.

Test results should be recorded after actual execution.

## Future Enhancements

- Student self-service login.
- Attendance management.
- Course enrollment interface.
- PDF result reports.
- Email notifications.
- Role-based access for multiple administrators.
- Cloud deployment and automated CI/CD.
- Expanded automated test coverage.

## Learning Outcomes

Through this project, the development and QA phases provide practical experience in:

- Java-based web application development.
- Spring Boot and MVC architecture.
- Database design and CRUD operations.
- Authentication and application security.
- Software testing methodologies.
- Debugging and defect management.
- Test documentation and quality assurance.

## Author

**Ved Dangat**

B.Tech – Computer Science and Engineering

MIT World Peace University, Pune

## Internship

**Yuva Internship Program**

Project: Student Management Portal – EDUSPHERE

## License

This project was developed for educational and internship purposes.
