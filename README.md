# Job Tracker API

A production-ready REST API for tracking job applications, 
built with Spring Boot and JWT Authentication.

## Tech Stack
- Java 17
- Spring Boot 3.4.5
- Spring Security + JWT
- MySQL
- JPA/Hibernate
- Maven

## Features
- User registration and login with JWT
- BCrypt password hashing
- Role based access control
- Job application CRUD (coming soon)

## How to Run

1. Clone the repo
2. Create a MySQL database named `jobtracker`
3. Copy `application-template.properties` to `application.properties`
4. Fill in your DB credentials and JWT secret
5. Run the app — tables will be created automatically

## API Endpoints

### Auth
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /auth/register | Public |
| POST | /auth/login | Public |

### User
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /user/all | Authenticated |

## Setup JWT Secret
Your jwt.secret must be at least 32 characters long.