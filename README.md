# Spring Boot Web Intro 🚀

Day 2 of my Spring Boot journey. This project moves beyond console applications to building a real REST API with a layered architecture.

## What I Built
A robust **Employee API** that handles HTTP requests and responses professionally.
- **DTO Pattern**: Implemented Data Transfer Objects to decouple the API from the internal database structure.
- **REST Controllers**: Handled `GET` and `POST` requests using Spring Web annotations.
- **JSON Processing**: Automated Java-to-JSON conversion using Jackson.

## Tech Stack
- **Java 21**
- **Spring Boot 4.0.2**
- **Spring Web** (REST APIs)
- **Lombok** (Boilerplate reduction)

## API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| `GET` | `/employees/{id}` | Fetch a specific employee by ID |
| `GET` | `/employees?age=25` | Filter employees by age (Query Param) |
| `POST` | `/employees` | Create a new employee (accepts JSON body) |

## Key Learnings
- **@RestController** vs @Controller: Understanding how to return data instead of views.
- **@RequestBody**: Deserializing incoming JSON payloads into Java Objects.
- **Layered Architecture**: Keeping the Controller clean by separating data concerns with DTOs.

---
*Learning alongside Coding Shuttle*
