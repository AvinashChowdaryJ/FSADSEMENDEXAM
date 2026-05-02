# Shipment Management System

A Spring Boot application for managing shipments using REST APIs with JPA and MySQL database.

## Project Structure

```
shipment-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/klef/fsad/exam/
│   │   │       ├── entity/
│   │   │       │   └── Shipment.java
│   │   │       ├── repository/
│   │   │       │   └── ShipmentRepository.java
│   │   │       ├── service/
│   │   │       │   └── ShipmentService.java
│   │   │       ├── controller/
│   │   │       │   └── ShipmentController.java
│   │   │       └── ShipmentApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Prerequisites

- **Java 11+** installed
- **Maven 3.6+** installed
- **MySQL 5.7+** running
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code with Java extensions)

## Setup Instructions

### Step 1: Create MySQL Database

Open MySQL Command Line or MySQL Workbench and run:

```sql
CREATE DATABASE fsadendexam;
```

### Step 2: Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fsadendexam?useSSL=false&serverTimezone=Asia/Kolkata&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root  # Change to your MySQL password
```

### Step 3: Build the Project

Open terminal in project directory and run:

```bash
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or after building:

```bash
java -jar target/shipment-management-1.0.0.jar
```

The application will start on `http://localhost:8080`

## REST API Endpoints

### Base URL: `http://localhost:8080/api/shipments`

---

### 1. **ADD SHIPMENT (POST)**

**Endpoint:** `POST /api/shipments`

**Description:** Add a new shipment to the system

**Request Body:**
```json
{
  "shipmentId": "SHIP001",
  "name": "Order-2024-001",
  "date": "2024-01-15",
  "status": "PENDING",
  "recipientName": "John Doe",
  "shippingAddress": "123 Main St, New York, NY 10001",
  "contactNumber": "+1-555-0123",
  "weight": 5.5,
  "cost": 25.99,
  "notes": "Fragile - Handle with care",
  "trackingNumber": "TRACK12345"
}
```

**Success Response (HTTP 201):**
```json
{
  "success": true,
  "message": "Shipment added successfully",
  "data": {
    "shipmentId": "SHIP001",
    "name": "Order-2024-001",
    "date": "2024-01-15",
    "status": "PENDING",
    "recipientName": "John Doe",
    "shippingAddress": "123 Main St, New York, NY 10001",
    "contactNumber": "+1-555-0123",
    "weight": 5.5,
    "cost": 25.99,
    "notes": "Fragile - Handle with care",
    "trackingNumber": "TRACK12345"
  }
}
```

**Error Response (HTTP 400):**
```json
{
  "error": "Shipment ID is required and cannot be null"
}
```

---

### 2. **UPDATE SHIPMENT (PUT)**

**Endpoint:** `PUT /api/shipments/{shipmentId}`

**Description:** Update an existing shipment

**Path Parameter:**
- `shipmentId`: ID of the shipment to update (e.g., SHIP001)

**Request Body:**
```json
{
  "status": "IN_TRANSIT",
  "trackingNumber": "TRACK98765",
  "notes": "Out for delivery"
}
```

**Success Response (HTTP 200):**
```json
{
  "success": true,
  "message": "Shipment updated successfully",
  "data": {
    "shipmentId": "SHIP001",
    "name": "Order-2024-001",
    "date": "2024-01-15",
    "status": "IN_TRANSIT",
    "recipientName": "John Doe",
    "shippingAddress": "123 Main St, New York, NY 10001",
    "contactNumber": "+1-555-0123",
    "weight": 5.5,
    "cost": 25.99,
    "notes": "Out for delivery",
    "trackingNumber": "TRACK98765"
  }
}
```

**Error Response (HTTP 404):**
```json
{
  "error": "Shipment with ID SHIP001 not found"
}
```

---

### 3. **GET SHIPMENT BY ID (GET)**

**Endpoint:** `GET /api/shipments/{shipmentId}`

**Description:** Retrieve a specific shipment by ID

**Example:** `GET /api/shipments/SHIP001`

**Success Response (HTTP 200):**
```json
{
  "success": true,
  "data": {
    "shipmentId": "SHIP001",
    "name": "Order-2024-001",
    "date": "2024-01-15",
    "status": "IN_TRANSIT",
    "recipientName": "John Doe",
    "shippingAddress": "123 Main St, New York, NY 10001",
    "contactNumber": "+1-555-0123",
    "weight": 5.5,
    "cost": 25.99,
    "notes": "Out for delivery",
    "trackingNumber": "TRACK98765"
  }
}
```

---

### 4. **GET ALL SHIPMENTS (GET)**

**Endpoint:** `GET /api/shipments`

**Description:** Retrieve all shipments

**Success Response (HTTP 200):**
```json
{
  "success": true,
  "count": 2,
  "data": [
    {
      "shipmentId": "SHIP001",
      "name": "Order-2024-001",
      "date": "2024-01-15",
      "status": "IN_TRANSIT",
      "recipientName": "John Doe",
      "shippingAddress": "123 Main St, New York, NY 10001",
      "contactNumber": "+1-555-0123",
      "weight": 5.5,
      "cost": 25.99,
      "notes": "Out for delivery",
      "trackingNumber": "TRACK98765"
    },
    {
      "shipmentId": "SHIP002",
      "name": "Order-2024-002",
      "date": "2024-01-16",
      "status": "DELIVERED",
      "recipientName": "Jane Smith",
      "shippingAddress": "456 Oak Ave, Los Angeles, CA 90001",
      "contactNumber": "+1-555-0124",
      "weight": 3.2,
      "cost": 15.50,
      "notes": "Delivered successfully",
      "trackingNumber": "TRACK54321"
    }
  ]
}
```

---

### 5. **DELETE SHIPMENT (DELETE)**

**Endpoint:** `DELETE /api/shipments/{shipmentId}`

**Description:** Delete a shipment

**Example:** `DELETE /api/shipments/SHIP001`

**Success Response (HTTP 200):**
```json
{
  "success": true,
  "message": "Shipment deleted successfully"
}
```

---

## Testing with cURL or Postman

### Using cURL:

**Add Shipment:**
```bash
curl -X POST http://localhost:8080/api/shipments \
  -H "Content-Type: application/json" \
  -d '{
    "shipmentId": "SHIP001",
    "name": "Order-2024-001",
    "date": "2024-01-15",
    "status": "PENDING",
    "recipientName": "John Doe",
    "shippingAddress": "123 Main St, New York, NY 10001",
    "contactNumber": "+1-555-0123",
    "weight": 5.5,
    "cost": 25.99,
    "notes": "Fragile - Handle with care",
    "trackingNumber": "TRACK12345"
  }'
```

**Update Shipment:**
```bash
curl -X PUT http://localhost:8080/api/shipments/SHIP001 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "IN_TRANSIT",
    "trackingNumber": "TRACK98765"
  }'
```

**Get All Shipments:**
```bash
curl -X GET http://localhost:8080/api/shipments
```

### Using Postman:

1. Import the collection or create requests manually
2. Set method to POST/PUT/GET/DELETE as needed
3. Set URL to `http://localhost:8080/api/shipments`
4. Add request body in JSON format for POST/PUT requests
5. Click Send

## Database Schema

The application automatically creates the `shipment` table with the following columns:

```sql
CREATE TABLE shipment (
  shipment_id VARCHAR(50) PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  date DATE NOT NULL,
  status VARCHAR(50) NOT NULL,
  recipient_name VARCHAR(100) NOT NULL,
  shipping_address VARCHAR(255) NOT NULL,
  contact_number VARCHAR(20) NOT NULL,
  weight DOUBLE,
  cost DOUBLE,
  notes VARCHAR(500),
  tracking_number VARCHAR(100)
);
```

## Important Notes

1. **Shipment ID**: Must be provided manually and cannot be null or empty
2. **Unique Constraint**: Each shipment ID must be unique
3. **Date Format**: Use ISO format (YYYY-MM-DD)
4. **Status Examples**: PENDING, IN_TRANSIT, DELIVERED, CANCELLED
5. **Partial Updates**: PUT endpoint supports partial updates - only provided fields will be updated

## Troubleshooting

### Database Connection Error
- Verify MySQL is running
- Check username and password in `application.properties`
- Ensure database `fsadendexam` exists

### Port Already in Use
- Change `server.port` in `application.properties`
- Or kill the process using port 8080

### Compilation Error
- Ensure Java 11+ is installed
- Run `mvn clean install` to download dependencies

## Git Commands for Version Control

See the next section for pushing to GitHub.
