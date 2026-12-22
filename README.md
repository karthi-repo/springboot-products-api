# Experiment 9: Spring Core & Spring Boot REST API

A minimal Spring Boot RESTful web service for managing products, demonstrating Spring MVC annotations (`@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PathVariable`, `@RequestBody`) and constructor-based **Dependency Injection** (`ProductService` injected into `ProductController`).

## Prerequisites
- JDK 17+
- Maven

## How to Run
```bash
mvn spring-boot:run
```
Server runs at `http://localhost:8080`.

## Endpoints
| Method | Endpoint | Description | Body |
| --- | --- | --- | --- |
| GET | `/api/products` | List all products | — |
| GET | `/api/products/{id}` | Get product by ID | — |
| POST | `/api/products` | Add a product | `{ "name": "Monitor", "price": 12000 }` |
| PUT | `/api/products/{id}` | Update a product | `{ "name": "LED Monitor", "price": 11500 }` |
| DELETE | `/api/products/{id}` | Delete a product | — |

## Example curl Commands
```bash
curl http://localhost:8080/api/products

curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Monitor","price":12000}'
```
