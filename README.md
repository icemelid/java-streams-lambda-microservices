# Java Streams, Lambda Expressions & Microservices

**Practical examples of Java Streams and Lambda Expressions applied to real-world microservices.**

This project explores Java functional programming through an Order Management domain, using practical examples of data processing, filtering, grouping, aggregation, and business logic.

The objective is to demonstrate how modern Java features can improve code readability, maintainability, and data-processing capabilities in enterprise applications.

## Technology Stack

- Java 21
- Spring Boot 4.2.1
- Maven
- Java Streams API
- Lambda Expressions
- Method References
- JUnit 5
- Jakarta Validation

## Project Structure

```text
com.icemelid.streamslambda
├── api
│   └── controller
├── application
│   └── service
├── domain
│   ├── enums
│   │   └── OrderStatus.java
│   └── model
│       ├── Customer.java
│       ├── Order.java
│       └── OrderItem.java
├── dto
│   ├── request
│   └── response
├── exception
├── functional
├── infrastructure
│   └── client
│       └── OrderDataProvider.java
└── streams
    └── OrderStreamService.java
```

## Domain Model

The project uses an Order Management scenario with the following entities:

- **Customer:** Customer identification and contact information.
- **Order:** Customer orders, their items, status, and creation date.
- **OrderItem:** Product information, quantity, unit price, and subtotal.
- **OrderStatus:** PENDING, PROCESSING, COMPLETED, CANCELLED, FAILED.

A sample data provider supplies orders and customers for testing and demonstrating stream operations.

## Implemented Java Streams Examples

### 1. FlatMap and Reduce

Calculate the total amount across all order items.

```java
public BigDecimal calculateTotalAmount(List<Order> orders) {
    return orders.stream()
            .flatMap(order -> order.items().stream())
            .map(OrderItem::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
}
```

Concepts covered:

- Stream pipelines
- `flatMap()`
- `map()`
- `reduce()`
- Method references

### 2. Filter

Select orders according to their status.

```java
List<Order> completedOrders = orders.stream()
        .filter(order -> order.status() == OrderStatus.COMPLETED)
        .toList();
```

Concepts covered:

- `filter()`
- Predicate functional interface
- Lambda expressions
- Stream terminal operations

### 3. GroupingBy

Group orders by their status.

```java
Map<OrderStatus, List<Order>> ordersByStatus = orders.stream()
        .collect(Collectors.groupingBy(Order::status));
```

Concepts covered:

- `Collectors`
- `groupingBy()`
- Method references
- Map and List collections
- Data grouping and classification

## Testing

The project includes JUnit 5 tests to validate stream-processing operations.

Run the complete Maven verification:

```bash
./mvnw clean verify
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean verify
```

## Planned Learning Roadmap

The project will progressively cover:

- Basic Stream operations: `filter()`, `map()`, `distinct()`, `sorted()`, `limit()`, `skip()`.
- Aggregation: `count()`, `min()`, `max()`, `reduce()`.
- Collectors: `groupingBy()`, `partitioningBy()`, `counting()`, `mapping()`, `summing()`.
- Functional interfaces: `Predicate`, `Function`, `Consumer`, `Supplier`, `Comparator`.
- Method references and constructor references.
- Optional and null handling.
- Exception handling in stream pipelines.
- Data transformation and validation.
- Business logic and microservice integration.
- Performance considerations and parallel streams.
- Testing and maintainability best practices.

## Project Goals

The main goals are to:

1. Apply functional programming concepts to realistic enterprise scenarios.
2. Develop readable and maintainable Java code.
3. Explore modern Java 21 capabilities.
4. Understand how Streams can support data processing in microservice architectures.
5. Demonstrate practical coding skills through incremental implementation and automated testing.

---

**Author:** Ignacio Cemeli Duran

**GitHub:** [icemelid](https://github.com/icemelid)

**Repository:** [java-streams-lambda-microservices](https://github.com/icemelid/java-streams-lambda-microservices)