# Patient Management System — Microservices with gRPC & Kafka

A hands-on learning project to explore microservices architecture, 
gRPC inter-service communication, and API Gateway patterns.

## Architecture

- **Patient-Service** — core service handling patient data (REST + gRPC)
- **Billing-Service** — consumes patient data via gRPC
- **Analytics-Service** — consumes patient data via gRPC
- **Auth-Service** — handles authentication
- **API-Gateway** — single entry point routing to all services

## Tech Stack

Java, Spring Boot, gRPC, Kafka, Docker, Maven

## How to Run

```bash
docker-compose up
```

## What I learned

- Designing service boundaries and inter-service communication
- Writing proto definitions and generating gRPC stubs
- Setting up an API Gateway with Spring Cloud
- Containerizing a multi-service app with Docker Compose