<div align="center">

# LogiRoute

### Smart Logistics & Optimization System

*Complex logistics. Smart decisions.*

Developed by **CyberHive Team**

[Overview](#project-overview) ·
[Features](#key-features) ·
[Technologies](#tech-stack) ·
[Architecture](#system-architecture) ·
[Error Handling](#error-handling) ·
[Algorithms](#algorithms--optimization) ·
[Getting Started](#getting-started)

</div>

---

## Project Overview

LogiRoute is a smart logistics and optimization system designed to simplify and improve logistics operations.

The system integrates route optimization, cargo allocation, fleet dispatching, dynamic pricing, package classification,
and simulated vehicle tracking into a unified solution.

Built with a focus on Clean Architecture, efficient algorithms, and software engineering best practices, LogiRoute aims
to provide an efficient, reliable, and maintainable logistics solution.

---

## Key Features

- **Route Optimization:** Find efficient delivery routes between warehouses.
- **Cargo Optimization:** Improve vehicle capacity utilization while respecting weight and volume constraints.
- **Fleet Dispatching:** Allocate vehicles to cover delivery zones efficiently.
- **Dynamic Pricing:** Calculate shipping costs based on base rates and additional charges.
- **Package Classification:** Predict package delivery sectors to support logistics decisions.
- **Vehicle Tracking:** Monitor vehicle movement through simulated real-time telemetry.

---

## Tech Stack

| Technology               | Purpose                                            |
|--------------------------|----------------------------------------------------|
| Kotlin                   | Core programming language                          |
| JDK 21                   | Java development and runtime environment           |
| Gradle                   | Build automation and dependency management         |
| Supabase                 | Database and data management                       |
| Ktor Client              | HTTP communication                                 |
| Koin                     | Dependency injection                               |
| Kotlin Coroutines & Flow | Asynchronous programming and reactive data streams |
| Kotlinx Serialization    | JSON serialization and deserialization             |

---

## System Architecture

LogiRoute follows Clean Architecture, separating business logic from data management and user interaction.

| Layer        | Responsibility                                                          |
|--------------|-------------------------------------------------------------------------|
| Presentation | User interaction and application execution                              |
| Domain       | Business logic, models, use cases, and repository interfaces            |
| Data         | Repository implementations, data mapping, and CSV/Supabase data sources |

This architecture promotes separation of concerns, loose coupling, testability, and maintainability, allowing data
sources to evolve without affecting the core business logic.

---

## Engineering Practices

- **Clean Code:** Writing readable, maintainable, and well-structured code.
- **SOLID Principles:** Promoting modularity, flexibility, and separation of responsibilities.
- **Dependency Injection:** Managing dependencies using Koin to reduce coupling.
- **Functional Programming:** Using declarative operations for data processing.
- **Refactoring:** Continuously improving code structure without changing its behavior.
- **Code Review:** Maintaining code quality through collaborative reviews and feedback.

---

## Error Handling

LogiRoute adopts **Functional Error Handling (Strategy A)** using Kotlin `Result` to manage success and failure
explicitly.

- **Data Layer:** Uses `runCatching` and `Result` to handle failures in repository operations where applicable.
- **Domain Layer:** Handles operation results and defines custom domain exceptions.
- **Presentation Layer:** Processes outcomes using `onSuccess` and `onFailure`.

Custom domain exceptions include:

- `EntityValidationException`
- `NetworkUnavailableException`
- `DatabaseConflictException`

This approach reduces excessive `try/catch` blocks while maintaining clear responsibilities across architectural layers.

---

## Design Patterns

| Pattern         | Application                                         |
|-----------------|-----------------------------------------------------|
| Strategy        | Switching between routing algorithms                |
| Decorator       | Extending pricing with additional services          |
| Command         | Encapsulating and executing operations              |
| State           | Managing shipment lifecycle and state transitions   |
| Adapter         | Integrating external APIs with domain contracts     |
| Template Method | Defining reusable workflows with customizable steps |

---

## Algorithms & Optimization

| Algorithm                  | Application                                         |
|----------------------------|-----------------------------------------------------|
| Breadth-First Search (BFS) | Finding routes with the fewest hops                 |
| Dijkstra's Algorithm       | Finding the shortest weighted path                  |
| Greedy Algorithm           | Fleet dispatching and delivery zone coverage        |
| Knapsack Algorithm         | Cargo selection within vehicle capacity constraints |
| K-Nearest Neighbors (KNN)  | Predicting package delivery sectors                 |
| Quick Sort                 | Sorting and organizing cargo                        |

---

## Getting Started

### Prerequisites

- JDK 21
- Git
- IntelliJ IDEA (recommended)

### Installation

Clone the repository:

```bash
git clone https://github.com/Cyber-Hive-Team/CyberHive.git
cd CyberHive
```

Build the project:

```bash
./gradlew build
```

Run the application:

```bash
./gradlew run
```

For Windows, use `.\gradlew.bat` instead of `./gradlew`.

---

## Testing & Code Quality

LogiRoute emphasizes software quality through automated testing, architecture validation, and static code analysis.

| Tool        | Purpose                 |
|-------------|-------------------------|
| Kotlin Test | Unit testing            |
| MockK       | Mocking dependencies    |
| Truth       | Test assertions         |
| Konsist     | Architecture validation |
| Detekt      | Static code analysis    |

Run tests:

```bash
./gradlew test
```

Run static code analysis:

```bash
./gradlew detekt
```
