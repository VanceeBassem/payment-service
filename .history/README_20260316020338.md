# Payment Gateway Service – Transaction Simulation

## Overview

The **Payment Gateway Service** is a Spring Boot microservice that simulates a payment processing system for dealers.
It supports **multi-tenancy**, **idempotent payment initiation**, and **asynchronous transaction completion**.

The service allows dealers to initiate payments and check their transaction status while ensuring **duplicate payment protection** using an `Idempotency-Key`.

---

# Architecture

The service follows a layered microservice architecture:

Controller → Service → Repository → Database

Client
│
▼
Controller Layer (REST APIs)
│
▼
Service Layer (Business Logic)
│
▼
Repository Layer (Spring Data JPA)
│
▼
H2 Database

Each microservice owns its **own database**, following the **database-per-service pattern**.

---

# Technologies Used

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Scheduler
* Spring Security
* H2 Database
* Lombok
* Maven

---

# Data Model

## PaymentTransaction

| Field     | Type                       |
| --------- | -------------------------- |
| id        | UUID                       |
| tenantId  | String                     |
| dealerId  | UUID                       |
| amount    | Decimal                    |
| method    | UPI / CARD / NET_BANKING   |
| status    | PENDING / SUCCESS / FAILED |
| requestId | Idempotency Key            |
| createdAt | Timestamp                  |
| updatedAt | Timestamp                  |

---

# Multi-Tenancy

All requests must include the header:

X-Tenant-Id

Example:

X-Tenant-Id: tenant1

Rules:

* Missing `X-Tenant-Id` → **400 Bad Request**
* Cross-tenant access → **403 Forbidden**
* All database queries are filtered by `tenantId`

---

# Idempotency

The API supports **idempotent payment initiation**.

Clients must send an `Idempotency-Key` header when initiating a payment.

Example:

Idempotency-Key: payment-request-123

Behavior:

* If the same key is reused, the service returns the **original transaction**
* Prevents duplicate payments if a request is retried

---

# Payment APIs

## Initiate Payment

POST /api/payment/initiate

Headers:

X-Tenant-Id
Idempotency-Key

Request Body:

{
"dealerId": "UUID",
"amount": 5000,
"method": "CARD"
}

Response:

{
"id": "transaction-uuid",
"dealerId": "UUID",
"amount": 5000,
"method": "CARD",
"status": "PENDING"
}

---

## Get Payment Status

GET /api/payment/{id}

Headers:

X-Tenant-Id

Example Response:

{
"id": "transaction-uuid",
"status": "SUCCESS",
"amount": 5000,
"method": "CARD"
}

---

# Asynchronous Payment Completion

Payments are initially created with the status:

PENDING

A scheduled background job automatically updates them to:

SUCCESS

after approximately **5 seconds** to simulate a real payment gateway.

This is implemented using **Spring Scheduler**.

---

# Security

All requests must include the `X-Tenant-Id` header.

Tenant isolation rules:

* Tenants cannot access other tenants' transactions
* If a transaction belongs to a different tenant → **403 Forbidden**

---

# Running the Service

1. Clone the repository

git clone https://github.com/your-repo/payment-service.git

2. Navigate to the project directory

cd payment-service

3. Run the application

mvn spring-boot:run

---

# H2 Database Console

URL:

http://localhost:8081/h2-console

JDBC URL:

jdbc:h2:mem:testdb

Username:

sa

Password:

(empty)

---

# Testing with Postman

### Initiate Payment

POST /api/payment/initiate

Headers:

X-Tenant-Id: tenant1
Idempotency-Key: payment-001

Body:

{
"dealerId": "UUID",
"amount": 2000,
"method": "CARD"
}

---

### Check Transaction Status

GET /api/payment/{transactionId}

Headers:

X-Tenant-Id: tenant1

---

