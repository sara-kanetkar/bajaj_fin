# Bajaj FinServ Spring Boot Webhook Solver

A Spring Boot application designed to handle webhook processing for Bajaj FinServ operations.

## Project Structure

```
springboot-webhook-solver/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── webhooksolver/
│                       ├── WebhookSolverApplication.java
│                       ├── model/
│                       │   └── WebhookResponse.java
│                       └── service/
│                           └── WebhookService.java
├── target/
│   └── springboot-webhook-solver-0.0.1-SNAPSHOT.jar
└── pom.xml
```

## Features

- Spring Boot webhook handling
- RESTful API endpoints
- JSON response processing
- Maven build configuration

## Download JAR File

### Direct Download Links

**Latest JAR (v0.0.1-SNAPSHOT):**
- [Download JAR](https://github.com/Sara-Kanetkar/bajaj_fin/raw/main/springboot-webhook-solver/target/springboot-webhook-solver-0.0.1-SNAPSHOT.jar)

### Alternative Download Method
```bash
curl -L -o springboot-webhook-solver-0.0.1-SNAPSHOT.jar \
https://github.com/Sara-Kanetkar/bajaj_fin/raw/main/springboot-webhook-solver/target/springboot-webhook-solver-0.0.1-SNAPSHOT.jar
```

### Using wget
```bash
wget https://github.com/Sara-Kanetkar/bajaj_fin/raw/main/springboot-webhook-solver/target/springboot-webhook-solver-0.0.1-SNAPSHOT.jar
```

## Running the Application

### Prerequisites
- Java 11 or higher
- Maven (for building from source)

### Run from JAR
```bash
java -jar springboot-webhook-solver-0.0.1-SNAPSHOT.jar
```

### Build from Source
```bash
git clone https://github.com/Sara-Kanetkar/bajaj_fin.git
cd bajaj_fin/springboot-webhook-solver
mvn clean package
java -jar target/springboot-webhook-solver-0.0.1-SNAPSHOT.jar
```

## API Endpoints

The application will be available at `http://localhost:8080` by default.

## Development

### Project Setup
1. Clone the repository
2. Import into your favorite IDE
3. Run `mvn clean install`
4. Start the application

### Build JAR
```bash
mvn clean package
```

The JAR file will be generated in the `target/` directory.

## License

This project is for educational/demonstration purposes.

---

**Repository:** [https://github.com/Sara-Kanetkar/bajaj_fin](https://github.com/Sara-Kanetkar/bajaj_fin)
