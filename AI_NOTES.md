# AI Notes

## AI Usage

I used Claude Sonnet 5 during the development of this project. Instead of asking it to generate 
the entire application at once, I used it as a coding assistant while building each part of the project.

I decided the overall design, project structure, API endpoints, and implementation approach.
AI mainly helped with writing code, explaining concepts, suggesting improvements, and reviewing 
implementation details whenever I got stuck.

---

## What AI Helped With

AI assisted with:

- Setting up the Spring Boot project
- Creating the model, repository, service, and controller classes
- Writing DTOs and validation annotations
- Implementing global exception handling
- Generating unit and controller tests
- Explaining Spring Boot annotations and project structure
- Reviewing API design and suggesting cleaner implementations

---

## Decisions I Made

The following decisions were mine:

- Chose Java 17 with Spring Boot.
- Used in-memory storage instead of a database.
- Used UUIDs as expense IDs.
- Used `BigDecimal` for monetary values.
- Designed category filtering using query parameters.
- Kept the API simple and focused on the assignment requirements instead of adding extra features.

---

## Testing

I verified the project by:

- Running all Maven tests.
- Testing each endpoint manually using Postman and cURL.
- Checking validation for invalid requests.
- Confirming that appropriate HTTP status codes (`200`, `201`, `400`, and `404`) were returned.
- Making sure totals and category filtering produced the expected results.

---

## Changes Made After AI Suggestions

During development, I reviewed AI-generated code and made several adjustments, including:

- Simplified parts of the service implementation.
- Improved validation messages.
- Fixed issues found while running the test cases.
- Updated controller tests to avoid shared in-memory state between test methods.
- Reviewed endpoint naming to keep the API consistent.

---

## What I Didn't Use

Some suggestions from AI were intentionally not included.

- No database integration.
- No Docker configuration.
- No Swagger/OpenAPI documentation.
- No authentication or authorization.
- No optional bonus features.

These were outside the scope of the assignment, so I focused on implementing the required functionality correctly.

---

## Overall Experience

AI was used as a development assistant rather than a code generator. It helped explain concepts, review code, 
and speed up development, while I made the implementation decisions, tested the application, and verified the
final behavior before completion.