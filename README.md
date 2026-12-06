# Spring Boot Redis Practical

A practical Spring Boot application demonstrating Redis integration, caching strategies, Redis data structures, persistence, eviction policies and security.

## Tech Stack

- Java 23
- Spring Boot 4.2.0
- Spring Data JPA
- Spring Data Redis
- Spring Cache
- PostgreSQL 16
- Redis 7
- Maven
- Docker

## Project Features

### 1. Employee Management API
- Create employee
- Retrieve employee by ID
- Retrieve all employees
- Update employee
- Delete employee
- Request validation
- Global exception handling

### 2. Redis Integration
- Redis connectivity using Docker
- RedisTemplate and StringRedisTemplate
- Redis CLI operations
- Object serialization using Jackson

### 3. Caching
- Manual caching (Cache Aside Pattern)
- Spring Cache abstraction
- `@Cacheable`
- `@CachePut`
- `@CacheEvict`
- `@Caching`
- Cache hit and miss
- TTL configuration
- Cache invalidation

### 4. Redis Data Structures
- String
- Hash
- List
- Set

### 5. Redis Persistence
- RDB snapshots
- AOF (Append Only File)

### 6. Memory Management
- Redis maxmemory configuration
- Eviction policies
- LRU eviction strategy

### 7. Redis Security
- Password authentication
- Spring Boot Redis password configuration
- Docker port binding

## Prerequisites

- Java 23
- Maven
- Docker Desktop
- PostgreSQL 16
- Redis 7

## Database Setup

Run PostgreSQL using Docker:

```bash
docker run -d \
  --name redis-postgres \
  -e POSTGRES_DB=redisdb \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres123 \
  -p 5434:5432 \
  -v redis_postgres_data:/var/lib/postgresql/data \
  postgres:16
```

## Redis Setup

Run Redis with password authentication and a named volume:

```bash
docker run -d \
  --name redis-cache \
  -p 127.0.0.1:6379:6379 \
  -v redis_data:/data \
  redis:7 \
  redis-server --requirepass redis123
```

For this local learning setup, the example password is `redis123`. Use a strong secret in real deployments.

## Application Configuration

Configure `application.properties`:

```properties
spring.application.name=redis-practical

spring.datasource.url=jdbc:postgresql://localhost:5434/redisdb
spring.datasource.username=postgres
spring.datasource.password=postgres123
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.data.redis.host=localhost
spring.data.redis.port=6379
spring.data.redis.password=redis123
```

## Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

Application URL:

```text
http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Redis CLI

Connect to Redis:

```bash
docker exec -it redis-cache redis-cli -a redis123
```

Check Redis:

```redis
PING
```

Expected response:

```text
PONG
```

## Learning Outcomes

Through this project, I explored:

- Integrating Redis with Spring Boot.
- Implementing caching in a REST API.
- Understanding cache consistency and invalidation.
- Working with Redis data structures.
- Configuring Redis persistence and memory policies.
- Securing Redis with password authentication.
- Running PostgreSQL and Redis using Docker.

## Future Improvements

- Redis Hash operations through Spring Boot.
- Cache stampede prevention.
- Cache penetration prevention.
- Redis persistence configuration through Docker Compose.
- Production-ready secrets management and Redis security.
