# Spring Boot WebFlux Demo

A reactive web application built with Spring Boot WebFlux.

## Technologies Used

- **Spring Boot 3.2.3**
- **Spring WebFlux** - Reactive web framework
- **Spring Data MongoDB Reactive** - Reactive database access
- **Project Reactor** - Reactive streams implementation
- **Lombok** - Reduce boilerplate code
- **Java 17**

## Project Structure

```
springboot-webflux-demo/
├── src/main/java/com/example/webflux/
│   ├── SpringbootWebfluxDemoApplication.java  (Main class)
│   ├── controller/
│   │   └── ProductController.java             (REST endpoints)
│   ├── model/
│   │   └── Product.java                       (Entity)
│   ├── repository/
│   │   └── ProductRepository.java             (Data access)
│   └── service/
│       └── ProductService.java                (Business logic)
├── src/main/resources/
│   └── application.properties                 (Configuration)
└── pom.xml
```

## API Endpoints

| Method | Endpoint                  | Description              |
|--------|---------------------------|--------------------------|
| GET    | /api/products             | Get all products         |
| GET    | /api/products/{id}        | Get product by ID        |
| POST   | /api/products             | Create a new product     |
| PUT    | /api/products/{id}        | Update a product         |
| DELETE | /api/products/{id}        | Delete a product         |
| GET    | /api/products/search      | Search products by name  |
| GET    | /api/products/price-range | Filter by price range    |

## Prerequisites

- Java 17+
- Maven 3.6+
- MongoDB running on localhost:27017

## Running the Application

```bash
# Navigate to project directory
cd springboot-webflux-demo

# Run with Maven
./mvnw spring-boot:run

# Or build and run the JAR
./mvnw clean package
java -jar target/springboot-webflux-demo-0.0.1-SNAPSHOT.jar
```

The application will start on **http://localhost:8081**

## Example Requests

### Create a Product
```bash
curl -X POST http://localhost:8081/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Laptop", "description": "Gaming Laptop", "price": 1299.99}'
```

### Get All Products
```bash
curl http://localhost:8081/api/products
```

### Search Products
```bash
curl "http://localhost:8081/api/products/search?name=laptop"
```

## Key Concepts

### Mono vs Flux
- **Mono<T>**: Returns 0 or 1 element (single result)
- **Flux<T>**: Returns 0 to N elements (stream of results)

### Why WebFlux?
- Non-blocking I/O
- Better resource utilization
- Handles more concurrent connections with fewer threads
- Ideal for microservices and streaming data
