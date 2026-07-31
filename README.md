# Smart Expense Tracker API

A simple REST API built with Java 17 and Spring Boot for managing personal expenses.

The application stores data in memory using a `ConcurrentHashMap`, so all data is lost when the application is restarted.
No database is required.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate the total of all expenses
- Calculate the total for a specific category
- Delete an expense by its ID
- Input validation with proper error responses

---

## API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/expenses` | Create a new expense |
| GET | `/api/expenses` | Get all expenses |
| GET | `/api/expenses?category=Food` | Get expenses by category |
| GET | `/api/expenses/total` | Get total of all expenses |
| GET | `/api/expenses/total?category=Food` | Get total for a category |
| DELETE | `/api/expenses/{id}` | Delete an expense |


## Request Example

```json
{
  "title": "Coffee",
  "amount": 4.50,
  "category": "Food",
  "date": "2026-07-01"
}
```

The server generates the `id` automatically.

## Validation Rules

- `title` cannot be empty
- `category` cannot be empty
- `amount` must be greater than zero
- `date` must be in `YYYY-MM-DD` format

If validation fails, the API returns **HTTP 400** with an error message.

If an expense is not found, the API returns **HTTP 404**.

---

## Requirements

- Java 17 or later
- Maven 3.9+

---

## Build

```bash
mvn clean install
```

---

## Run

```bash
mvn spring-boot:run
```

The application starts on:

```
http://localhost:8080
```

---

## Sample Requests

Create an expense

```bash
curl -X POST http://localhost:8080/api/expenses \
-H "Content-Type: application/json" \
-d "{\"title\":\"Coffee\",\"amount\":4.50,\"category\":\"Food\",\"date\":\"2026-07-01\"}"
```

Get all expenses

```bash
curl http://localhost:8080/api/expenses
```

Get total amount

```bash
curl http://localhost:8080/api/expenses/total
```

---

## Running Tests

```bash
mvn test
```

The project contains:

- Service layer unit tests
- Controller tests using MockMvc

---

## Project Structure

```
smart-expense-tracker
│
├── pom.xml
├── README.md
├── AI_NOTES.md
│
├── src
│   ├── controller
│   ├── dto
│   ├── exception
│   ├── model
│   ├── repository
│   ├── service
│   └── SmartExpenseTrackerApplication.java
│
└── tests
    ├── controller
    └── service
```

> This project uses a custom project structure (`src/` and `tests/`) instead of Maven's default `src/main/java` and `src/test/java`.
> The source directories are configured in `pom.xml`, so Maven commands work normally.

---

## Design Decisions

- Uses an in-memory `ConcurrentHashMap` for storage.
- UUID is used as the expense identifier.
- `BigDecimal` is used for monetary values to avoid floating-point precision issues.
- Category filtering is implemented using query parameters instead of separate endpoints.
- Validation is handled using Jakarta Bean Validation.
- Global exception handling provides consistent JSON error responses.

---

## Technologies Used

- Java 17
- Spring Boot
- Maven
- JUnit 5
- MockMvc
- Jackson

---

## Notes

This project was developed as part of a backend assignment.
The focus was on implementing the required REST APIs, 
validation, testing, and clean project organization rather
than adding database persistence or additional features.