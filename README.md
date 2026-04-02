# Redis Cache Demo – Spring Boot

A production-ready **Spring Boot application** demonstrating how to implement **high-performance caching using Redis** to reduce database load and improve API response time.

This project showcases **modern backend engineering practices**, including clean architecture, DTO mapping with MapStruct, validation, and cache abstraction using Spring.

---

## Overview

In traditional applications, every API request hits the database, which can lead to **high latency and performance bottlenecks**. This project solves that problem by introducing **Redis as an in-memory cache layer**.

The application follows a **read-through caching strategy**, where frequently accessed data is stored in Redis and served directly from memory instead of querying the database repeatedly.

---

## Key Features

* **Redis Caching Integration**

  * Uses Spring Cache abstraction (`@Cacheable`, `@CachePut`, `@CacheEvict`)
  * Reduces database hits significantly
  * Improves API response time

* **MySQL Database Integration**

  * Persistent storage using Spring Data JPA
  * Entity management with Hibernate

* **DTO Mapping with MapStruct**

  * Clean separation between Entity and API layer
  * Supports partial updates (PATCH)

* **Validation**

  * Request validation using Jakarta Validation
  * Supports validation groups for Create & Update

* **Swagger (OpenAPI) Documentation**

  * Interactive API documentation
  * Easy API testing via UI

* **Layered Architecture**

  * Controller → Service → Repository
  * Follows best practices for maintainability

* **Docker Support**

  * Redis and MySQL via Docker Compose
  * Easy local setup

---

## Architecture

```plaintext
Client → Controller → Service → Repository → Database
                       ↓
                   Redis Cache
```

---

## Caching Flow

```plaintext
POST → Data saved in DB

GET (First Call)
→ Cache MISS
→ Fetch from DB
→ Store in Redis

GET (Second Call)
→ Cache HIT
→ Return from Redis (fast)
```

---

## Tech Stack

* **Backend:** Spring Boot 3.x
* **Caching:** Redis
* **Database:** MySQL
* **ORM:** Hibernate (JPA)
* **Mapping:** MapStruct
* **Validation:** Jakarta Validation
* **Documentation:** OpenAPI (Swagger)
* **Build Tool:** Maven
* **Containerization:** Docker

---

## Configuration Highlights

* Redis configured with custom JSON serializer
* Support for `LocalDateTime` using Jackson JSR310 module
* Cache TTL configured for automatic expiration
* Clean and extensible configuration setup

---

## API Endpoints

| Method | Endpoint              | Description          |
| ------ | --------------------- | -------------------- |
| POST   | /api/v1/accounts      | Create account       |
| GET    | /api/v1/accounts/{id} | Get account (cached) |
| PUT    | /api/v1/accounts/{id} | Update account       |
| PATCH  | /api/v1/accounts/{id} | Partial update       |
| DELETE | /api/v1/accounts/{id} | Delete account       |

---

## How to Run Project

```bash
mvn clean package
docker-compose up --build
```

---

## Access APIs

* Swagger UI: http://localhost:7777/swagger-ui.html

---

## MySQL Access

### Using MySQL Workbench

* Host: localhost
* Port: 3307
* Username: root
* Password: root

### Using CLI

```bash
docker exec -it mysql mysql -u root -p
```

---

## Redis Access

### Using Redis CLI

```bash
docker exec -it redis redis-cli
```

### Commands

```bash
KEYS *
GET accounts::1
```

---

## Redis Verification

To verify caching:

1. Call GET API twice
2. First call → DB hit
3. Second call → Redis hit

---

## Notes

* POST request stores data only in DB
* Cache is populated only on GET (`@Cacheable`)
* Redis key format: `accounts::id`
* Second request is always faster due to cache

---

## Common Issues Handled

* Redis connection failures
* Serialization issues with LocalDateTime
* Cache not populating on POST
* Swagger configuration errors

---

## Production Considerations

* Cache TTL tuning
* Cache invalidation strategies
* Redis clustering
* Monitoring & logging
* Secure configuration (no hardcoded credentials)

---

## Learning Outcomes

This project helps understand:

* How caching improves performance
* Difference between DB and in-memory storage
* Spring Cache abstraction
* Redis integration in real-world applications
* Clean backend architecture

---

## Interview Insight

**“This project demonstrates how Redis caching can significantly improve application performance by reducing database load through in-memory data storage and efficient cache management strategies.”**

---

## Author

Developed by **Aadil Noor**
