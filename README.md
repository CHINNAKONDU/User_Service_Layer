# Student CRUD – Spring Boot

A Spring Boot REST application that performs CRUD (Create, Read, Update, Delete) operations on student records.

## Features

- Add a new student
- View all students or a single student by ID
- Update student details
- Delete a student

## Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Maven
- Database: [MySQL / H2 / PostgreSQL]

## Prerequisites

- JDK 17 or later
- Maven (or use the included `mvnw` wrapper)
- [MySQL, if used]
- Git

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/CHINNAKONDU/student-crud-spring-boot.git
cd student-crud-spring-boot
```

### 2. Configure the database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the application

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

The app starts at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint          | Description          |
|--------|-------------------|----------------------|
| POST   | `/students`       | Create a student     |
| GET    | `/students`       | Get all students     |
| GET    | `/students/{id}`  | Get a student by ID  |
| PUT    | `/students/{id}`  | Update a student     |
| DELETE | `/students/{id}`  | Delete a student     |

### Sample request body

```json
{
  "name": "Ravi Kumar",
  "email": "ravi@example.com",
  "course": "Computer Science"
}
```

## Project Structure

```
student-crud-spring-boot/
├── .mvn/wrapper/
├── src/
│   ├── main/java/        # Controller, Service, Repository, Entity
│   └── main/resources/   # application.properties
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Testing

```bash
./mvnw test
```

## Author

**CHINNAKONDU** – [GitHub](https://github.com/CHINNAKONDU)

## License

This project is open source and available under the MIT License.
