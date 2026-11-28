# Project Context

## Overview
- **Project**: BookMyShow-style movie ticket booking backend
- **Base Package**: `com.example.ticketbooking`

## Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.x
- **Build Tool**: Maven
- **Database**: PostgreSQL (Spring Data JPA)
- **Cache / Locking**: Redis
- **Security**: Spring Security + JWT
- **Utilities**: Lombok
- **API Documentation**: Swagger (`springdoc`)
- **Testing**: JUnit 5, Mockito
- **Containerization**: Docker

## Architecture
Layered architecture under `com.example.ticketbooking`:
- `controller`
- `service`
- `repository`
- `entity`
- `dto`
- `exception`
- `config`
- `security`
- `scheduler`

## Engineering Rules
- Never expose entities in APIs; always use DTOs.
- Use `@ControllerAdvice` for global exception handling.
- Use Bean Validation on all request DTOs.
- Use constructor injection only.
- Write clean code with short comments for tricky logic.
- Do not add features that have not been asked for.
