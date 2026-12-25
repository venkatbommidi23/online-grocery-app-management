# Online Grocery – Order Management System

A RESTful backend application built using Java, Spring Boot, Spring Data JPA, and MySQL to manage customers, grocery items, and customer orders.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Gradle
- Lombok
- REST APIs
- Postman

## Features

### Customer Management
- Create a new customer.
- Retrieve all customers.
- Retrieve a customer by ID.

### Grocery Item Management
- Create grocery items.
- Retrieve all grocery items.
- Retrieve a grocery item by ID.
- Update grocery item details.
- Delete grocery items.

### Order Management
- Place orders for customers.
- Add multiple grocery items to an order.
- Validate requested quantities.
- Check available stock before placing an order.
- Automatically reduce stock after a successful order.
- Calculate the total order price.
- Maintain order and order-item relationships.

### Exception Handling
- Handle customers and grocery items that do not exist.
- Validate requested quantities.
- Handle insufficient stock.
- Return appropriate HTTP status codes.

### Transaction Management
- Uses `@Transactional` to ensure database consistency.
- Rolls back database changes if an order operation fails.

## Project Structure

```text
src/main/java/com/grocery/ordermanagement/
    ├── controller/
    ├── dto/
    ├── entity/
    ├── repository/
    ├── service/
    └── OrdermanagementApplication.java
```

## Database Configuration

1. Install and start MySQL.
2. Create the database:

```sql
CREATE DATABASE grocery_db;
```

3. Configure your database credentials using environment variables.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/grocery_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD:}
```

4. The application uses Hibernate to update the database schema.

## Running the Application

Clone the repository:

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

Navigate into the project:

```bash
cd ordermanagement
```

Set your MySQL password as the `DB_PASSWORD` environment variable if required.

Run the application using Gradle:

```bash
./gradlew bootRun
```

On Windows:

```bash
gradlew.bat bootRun
```

The application runs at:

`http://localhost:8084`

## API Endpoints

### Customer APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Create customer |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{customerId}` | Get customer by ID |

### Grocery Item APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/grocery-items` | Create grocery item |
| GET | `/api/grocery-items` | Get all grocery items |
| GET | `/api/grocery-items/{groceryId}` | Get grocery item by ID |
| PUT | `/api/grocery-items/{groceryId}` | Update grocery item |
| DELETE | `/api/grocery-items/{groceryId}` | Delete grocery item |

### Order API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders/{customerId}` | Place an order |

Example request:

```json
{
    "2": 2,
    "3": 3
}
```

Here:
- `2` and `3` are grocery item IDs.
- The values represent the requested quantities.

## Testing

APIs were tested using Postman, including:

- Successful customer and grocery item operations.
- Successful order placement.
- Total price calculation.
- Grocery stock reduction.
- Insufficient stock validation.
- Invalid customer and grocery item IDs.
- Zero and negative quantity validation.
- Transaction rollback on failed orders.

## Learning Outcomes

- Building REST APIs using Spring Boot.
- Understanding layered architecture.
- Implementing JPA entity relationships.
- Working with Spring Data JPA repositories.
- Managing database transactions.
- Implementing exception handling.
- Testing REST APIs using Postman.

## Author

Java Backend Development Project