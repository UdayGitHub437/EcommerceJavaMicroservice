# Shopping API

A production-ready RESTful Shopping API built with **Java 17**, **Spring Boot 3**, and **Spring Data JPA**.

## Features

- **Products** — CRUD, search by name/description, filter by category or price range, soft-delete, stock management
- **Categories** — Full CRUD with uniqueness validation
- **Cart** — Session-based shopping cart with add, update, remove, and clear operations
- **Orders** — Place orders with stock deduction, track status, cancel with stock restoration
- **Validation** — Bean Validation on all request DTOs with structured error responses
- **Swagger UI** — Interactive API docs at `/swagger-ui.html`
- **H2 Console** — In-browser database explorer at `/h2-console` (dev only)
- **PostgreSQL support** — Swap to Postgres by activating the `postgres` profile

## Tech Stack

| Layer        | Technology                          |
|--------------|-------------------------------------|
| Language     | Java 17                             |
| Framework    | Spring Boot 3.2                     |
| Persistence  | Spring Data JPA + Hibernate         |
| Database     | H2 (dev) / PostgreSQL (prod)        |
| Validation   | Jakarta Bean Validation             |
| API Docs     | SpringDoc OpenAPI 3 (Swagger UI)    |
| Build        | Apache Maven 3.6+                   |

## Project Structure

```
shopping-api/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/example/shoppingapi/
    │   │   ├── ShoppingApiApplication.java
    │   │   ├── config/
    │   │   │   ├── DataInitializer.java       ← seeds sample data on startup
    │   │   │   └── OpenApiConfig.java
    │   │   ├── controller/
    │   │   │   ├── CategoryController.java
    │   │   │   ├── ProductController.java
    │   │   │   ├── CartController.java
    │   │   │   └── OrderController.java
    │   │   ├── dto/
    │   │   │   ├── ApiError.java
    │   │   │   ├── CartItemRequest.java
    │   │   │   ├── CategoryRequest.java
    │   │   │   ├── OrderRequest.java
    │   │   │   └── ProductRequest.java
    │   │   ├── exception/
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── ResourceNotFoundException.java
    │   │   ├── model/
    │   │   │   ├── Cart.java
    │   │   │   ├── CartItem.java
    │   │   │   ├── Category.java
    │   │   │   ├── Order.java
    │   │   │   ├── OrderItem.java
    │   │   │   └── Product.java
    │   │   ├── repository/
    │   │   │   ├── CartRepository.java
    │   │   │   ├── CategoryRepository.java
    │   │   │   ├── OrderRepository.java
    │   │   │   └── ProductRepository.java
    │   │   └── service/
    │   │       ├── CartService.java
    │   │       ├── CategoryService.java
    │   │       ├── OrderService.java
    │   │       └── ProductService.java
    │   └── resources/
    │       ├── application.properties          ← H2 / dev config
    │       └── application-postgres.properties ← PostgreSQL config
    └── test/
        ├── java/…/ShoppingApiApplicationTests.java
        └── resources/application.properties
```

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+

### Run with H2 (no setup needed)

```bash
cd shopping-api
mvn spring-boot:run
```

The API starts on **http://localhost:8080**. Sample data (categories + products) is inserted automatically.

### Useful URLs

| URL                                      | Description           |
|------------------------------------------|-----------------------|
| `http://localhost:8080/swagger-ui.html`  | Interactive API docs  |
| `http://localhost:8080/api-docs`         | Raw OpenAPI JSON      |
| `http://localhost:8080/h2-console`       | H2 browser console    |
| `http://localhost:8080/api/products`     | Product listing       |
| `http://localhost:8080/api/categories`   | Category listing      |

### Run with PostgreSQL

1. Create a database: `CREATE DATABASE shoppingdb;`
2. Run with the postgres profile:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgres \
    -Dspring-boot.run.jvmArguments="\
    -DDB_USERNAME=youruser \
    -DDB_PASSWORD=yourpass"
```

Or set environment variables `DB_USERNAME` and `DB_PASSWORD` before running.

### Build a fat JAR

```bash
mvn clean package
java -jar target/shopping-api-1.0.0.jar
```

### Run tests

```bash
mvn test
```

## API Reference

### Categories — `/api/categories`

| Method | Path                 | Description           |
|--------|----------------------|-----------------------|
| GET    | `/api/categories`    | List all categories   |
| GET    | `/api/categories/{id}` | Get category by ID  |
| POST   | `/api/categories`    | Create category       |
| PUT    | `/api/categories/{id}` | Update category     |
| DELETE | `/api/categories/{id}` | Delete category     |

### Products — `/api/products`

| Method | Path                          | Description                        |
|--------|-------------------------------|------------------------------------|
| GET    | `/api/products`               | List all active products (paginated)|
| GET    | `/api/products/{id}`          | Get product by ID                  |
| GET    | `/api/products/search?q=...`  | Search by name/description         |
| GET    | `/api/products/category/{id}` | Filter by category                 |
| GET    | `/api/products/price-range?min=&max=` | Filter by price range    |
| POST   | `/api/products`               | Create product                     |
| PUT    | `/api/products/{id}`          | Update product                     |
| PATCH  | `/api/products/{id}/stock?delta=N` | Adjust stock (+/-)           |
| DELETE | `/api/products/{id}`          | Soft-delete product                |

### Cart — `/api/cart`

Cart is session-based. Pass `X-Session-Id: <your-session-id>` header on every request.

| Method | Path                        | Description              |
|--------|-----------------------------|--------------------------|
| GET    | `/api/cart`                 | Get or create cart       |
| POST   | `/api/cart/items`           | Add item to cart         |
| PUT    | `/api/cart/items/{itemId}?quantity=N` | Update quantity |
| DELETE | `/api/cart/items/{itemId}`  | Remove item from cart    |
| DELETE | `/api/cart`                 | Clear entire cart        |

### Orders — `/api/orders`

| Method | Path                              | Description                  |
|--------|-----------------------------------|------------------------------|
| GET    | `/api/orders`                     | List all orders (paginated)  |
| GET    | `/api/orders/{id}`                | Get order by ID              |
| GET    | `/api/orders/by-email?email=...`  | Orders by customer email     |
| GET    | `/api/orders/by-status?status=...`| Orders by status             |
| POST   | `/api/orders`                     | Place new order              |
| PATCH  | `/api/orders/{id}/status?status=..`| Update order status         |
| POST   | `/api/orders/{id}/cancel`         | Cancel order + restore stock |

#### Order statuses: `PENDING` → `CONFIRMED` → `SHIPPED` → `DELIVERED` / `CANCELLED`

## Example Requests

### Create a product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop Stand","price":45.99,"stockQuantity":20,"categoryId":1}'
```

### Add to cart
```bash
curl -X POST http://localhost:8080/api/cart/items \
  -H "Content-Type: application/json" \
  -H "X-Session-Id: user-session-abc" \
  -d '{"productId":1,"quantity":2}'
```

### Place an order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Jane Smith",
    "customerEmail": "jane@example.com",
    "shippingAddress": "123 Main St, Springfield",
    "items": [{"productId": 1, "quantity": 1}]
  }'
```

## Switching to a Real Database

The H2 in-memory database is fine for development but data is lost on restart. To use PostgreSQL:

1. Add the PostgreSQL driver to `pom.xml` (uncomment the commented dependency, or add):
   ```xml
   <dependency>
       <groupId>org.postgresql</groupId>
       <artifactId>postgresql</artifactId>
       <scope>runtime</scope>
   </dependency>
   ```
2. Activate the `postgres` profile as shown above.
3. Change `spring.jpa.hibernate.ddl-auto` to `validate` and use Flyway or Liquibase for migrations in production.
