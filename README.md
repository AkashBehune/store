# Spring Boot Java Demo Project

A simple REST API for practicing Java, Maven, IntelliJ IDEA, Docker, and CI/CD.

## Requirements
- Java 17+
- Maven 3.6.3+ (a recent Maven version is recommended)
- IntelliJ IDEA (optional)

## Run in IntelliJ
1. Extract this ZIP.
2. In IntelliJ IDEA choose **File > Open**, select the extracted `spring-boot-demo` directory.
3. Let Maven import the `pom.xml` dependencies (internet needed for first download).
4. Run `DemoApplication.java` using the green Run button.

## Run in a terminal
```bash
mvn spring-boot:run
```

## Test endpoints
- http://localhost:8080/
- http://localhost:8080/welcome
- http://localhost:8080/api/hello/Akash
- http://localhost:8080/actuator/health

## Build and run the JAR
```bash
mvn clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Docker
```bash
mvn clean package
docker build -t spring-boot-demo .
docker run --rm -p 8080:8080 spring-boot-demo
```

## Test
```bash
mvn test
```
