# Stage 1: Build
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

COPY . .

RUN mvn dependency:go-offline -B
RUN mvn clean package

# Stage 2: Runtime
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app
COPY --from=builder /app/Billing-Service/target/*.jar app.jar

EXPOSE 4001
EXPOSE 9001
ENTRYPOINT ["java","-jar","app.jar"]
