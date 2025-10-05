🛒 E-Commerce Microservices Project

This is a Java-based e-commerce backend system built using Spring Boot, following a microservice architecture. The project exposes RESTful APIs for managing users, products, wishlists, and orders.

🧩 Microservices Overview

🧠 Discovery Service (Eureka)
Service registry for discovering and managing other microservices.

🌐 API Gateway
Entry point for routing external requests to the appropriate service.

👤 User Service
Handles user registration, authentication, and profile management.

📦 Product Service
Manages products, categories, and pricing.

💖 Wishlist Service
Allows users to save and retrieve products they wish to buy.

🧾 Order Service
Handles order placement, order items, and payment totals.

🔗 Service Communication
Services communicate via Feign Clients
UserService and ProductService are used by OrderService and WishlistService to fetch necessary data.

⚙️ Technologies Used

- Java 17
- Spring Boot
- Spring Cloud (Eureka, Gateway, Feign)
- Spring Data JPA (Hibernate)
- Postgresql
- Maven
- Lombok
- Postman

📐 Architecture
[Client] ---> [API Gateway] ---> [User Service]
---> [Product Service]
---> [Order Service]
---> [Wishlist Service]
|
[Feign → User/Product]

✅ Features

- RESTful CRUD operations for each service
- Centralized error handling with @ControllerAdvice
- DTO-based responses for clean API design
- Dependency injection & layered architecture (Controller → Service → Repository)