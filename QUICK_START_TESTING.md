# Quick Start & Testing Guide

## 📋 Quick Overview

This is a **Spring Boot REST API** for managing shipments. The application:
- ✅ Accepts POST requests to add shipments
- ✅ Accepts PUT requests to update shipments
- ✅ Uses JPA with MySQL database
- ✅ Validates that shipment IDs are manually provided and not null
- ✅ Stores data in `fsadendexam` database

---

## 🚀 Running the Application

### Prerequisites Check

Before running, ensure you have:
1. **Java 11 or higher**
   ```bash
   java -version
   ```

2. **Maven 3.6 or higher**
   ```bash
   mvn -version
   ```

3. **MySQL Server running**
   - Verify MySQL is installed and running
   - Port: 3306 (default)

---

### Step-by-Step Running Guide

#### Step 1: Create MySQL Database

Open MySQL Command Line:
```bash
mysql -u root -p
```

Enter your password, then run:
```sql
CREATE DATABASE fsadendexam;
EXIT;
```

#### Step 2: Update Database Credentials

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fsadendexam?useSSL=false&serverTimezone=Asia/Kolkata&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_mysql_password  # <-- Change this
```

#### Step 3: Build the Project

```bash
cd c:\Users\ASUS\Desktop\31003fsadsemendexam
mvn clean install
```

Wait for dependencies to download and build to complete.

#### Step 4: Run the Application

**Option A - Using Maven:**
```bash
mvn spring-boot:run
```

**Option B - Using JAR:**
```bash
java -jar target/shipment-management-1.0.0.jar
```

**Expected Output:**
```
=====================================
Shipment Management System Started
=====================================
```

The application runs on: `http://localhost:8080`

---

## 🧪 Testing the APIs

### Test 1: Add a Shipment (POST Request)

**Using Postman:**

1. Open Postman
2. Create a new request
3. Set Method: **POST**
4. Set URL: `http://localhost:8080/api/shipments`
5. Go to **Body** tab → Select **raw** → Select **JSON**
6. Paste this data:

```json
{
  "shipmentId": "SHIP001",
  "name": "Electronics Order",
  "date": "2024-01-15",
  "status": "PENDING",
  "recipientName": "Avinash Chowdary",
  "shippingAddress": "123 Main Street, City, State 12345",
  "contactNumber": "+91-9876543210",
  "weight": 2.5,
  "cost": 1500.00,
  "notes": "Handle with care - Electronics",
  "trackingNumber": "TRK123456789"
}
```

7. Click **Send**

**Expected Response (201 Created):**
```json
{
  "success": true,
  "message": "Shipment added successfully",
  "data": {
    "shipmentId": "SHIP001",
    "name": "Electronics Order",
    "date": "2024-01-15",
    "status": "PENDING",
    "recipientName": "Avinash Chowdary",
    "shippingAddress": "123 Main Street, City, State 12345",
    "contactNumber": "+91-9876543210",
    "weight": 2.5,
    "cost": 1500.0,
    "notes": "Handle with care - Electronics",
    "trackingNumber": "TRK123456789"
  }
}
```

---

### Test 2: Update a Shipment (PUT Request)

**Using Postman:**

1. Create a new request
2. Set Method: **PUT**
3. Set URL: `http://localhost:8080/api/shipments/SHIP001`
4. Go to **Body** tab → Select **raw** → Select **JSON**
5. Paste this data:

```json
{
  "status": "IN_TRANSIT",
  "notes": "Package picked up from warehouse",
  "trackingNumber": "TRK987654321"
}
```

6. Click **Send**

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "Shipment updated successfully",
  "data": {
    "shipmentId": "SHIP001",
    "name": "Electronics Order",
    "date": "2024-01-15",
    "status": "IN_TRANSIT",
    "recipientName": "Avinash Chowdary",
    "shippingAddress": "123 Main Street, City, State 12345",
    "contactNumber": "+91-9876543210",
    "weight": 2.5,
    "cost": 1500.0,
    "notes": "Package picked up from warehouse",
    "trackingNumber": "TRK987654321"
  }
}
```

---

### Test 3: Get All Shipments (GET Request)

**Using Postman:**

1. Create a new request
2. Set Method: **GET**
3. Set URL: `http://localhost:8080/api/shipments`
4. Click **Send**

**Expected Response (200 OK):**
```json
{
  "success": true,
  "count": 1,
  "data": [
    {
      "shipmentId": "SHIP001",
      "name": "Electronics Order",
      "date": "2024-01-15",
      "status": "IN_TRANSIT",
      "recipientName": "Avinash Chowdary",
      "shippingAddress": "123 Main Street, City, State 12345",
      "contactNumber": "+91-9876543210",
      "weight": 2.5,
      "cost": 1500.0,
      "notes": "Package picked up from warehouse",
      "trackingNumber": "TRK987654321"
    }
  ]
}
```

---

### Test 4: Get Specific Shipment (GET Request)

**Using Postman:**

1. Create a new request
2. Set Method: **GET**
3. Set URL: `http://localhost:8080/api/shipments/SHIP001`
4. Click **Send**

**Expected Response (200 OK):**
```json
{
  "success": true,
  "data": {
    "shipmentId": "SHIP001",
    "name": "Electronics Order",
    "date": "2024-01-15",
    "status": "IN_TRANSIT",
    "recipientName": "Avinash Chowdary",
    "shippingAddress": "123 Main Street, City, State 12345",
    "contactNumber": "+91-9876543210",
    "weight": 2.5,
    "cost": 1500.0,
    "notes": "Package picked up from warehouse",
    "trackingNumber": "TRK987654321"
  }
}
```

---

### Test 5: Delete a Shipment (DELETE Request)

**Using Postman:**

1. Create a new request
2. Set Method: **DELETE**
3. Set URL: `http://localhost:8080/api/shipments/SHIP001`
4. Click **Send**

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "Shipment deleted successfully"
}
```

---

## 🔍 Testing with cURL (Command Line)

If you prefer command line testing, use cURL:

### Add Shipment:
```bash
curl -X POST http://localhost:8080/api/shipments ^
  -H "Content-Type: application/json" ^
  -d "{\"shipmentId\": \"SHIP002\", \"name\": \"Books Order\", \"date\": \"2024-01-16\", \"status\": \"PENDING\", \"recipientName\": \"John Doe\", \"shippingAddress\": \"456 Oak Ave\", \"contactNumber\": \"+1-555-0123\", \"weight\": 1.5, \"cost\": 500.00, \"notes\": \"Fragile\", \"trackingNumber\": \"TRK111111111\"}"
```

### Update Shipment:
```bash
curl -X PUT http://localhost:8080/api/shipments/SHIP002 ^
  -H "Content-Type: application/json" ^
  -d "{\"status\": \"DELIVERED\"}"
```

### Get All Shipments:
```bash
curl http://localhost:8080/api/shipments
```

### Get Specific Shipment:
```bash
curl http://localhost:8080/api/shipments/SHIP002
```

### Delete Shipment:
```bash
curl -X DELETE http://localhost:8080/api/shipments/SHIP002
```

---

## ✅ Validation Rules

The application enforces these rules:

| Rule | Implementation |
|------|-----------------|
| Shipment ID is required | ✓ Mandatory, cannot be null/empty |
| Shipment ID is unique | ✓ Primary key constraint |
| Shipment ID must be manually provided | ✓ No auto-generation |
| Name cannot be null | ✓ @Column(nullable = false) |
| Date cannot be null | ✓ @Column(nullable = false) |
| Status cannot be null | ✓ @Column(nullable = false) |
| Recipient Name cannot be null | ✓ @Column(nullable = false) |
| Shipping Address cannot be null | ✓ @Column(nullable = false) |
| Contact Number cannot be null | ✓ @Column(nullable = false) |

---

## 🛠️ Troubleshooting

### Issue: "Connection refused" when adding shipment

**Solution:**
1. Verify MySQL is running
2. Check database credentials in `application.properties`
3. Ensure database `fsadendexam` exists

### Issue: "Shipment ID already exists"

**Solution:**
- Use a different shipment ID
- The error message will tell you which ID is duplicate

### Issue: "Shipment ID is required"

**Solution:**
- Include `shipmentId` field in POST request body
- Make sure it's not null or empty

### Issue: "Shipment with ID SHIP001 not found"

**Solution:**
- Check if the shipment ID exists
- Use GET /api/shipments to see all shipments

---

## 📊 Database Verification

To verify data in the database:

```bash
# Open MySQL
mysql -u root -p

# Select database
USE fsadendexam;

# View all shipments
SELECT * FROM shipment;

# View specific shipment
SELECT * FROM shipment WHERE shipment_id = 'SHIP001';
```

---

## 🎯 Key API Endpoints Summary

| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | /api/shipments | Add new shipment |
| PUT | /api/shipments/{id} | Update shipment |
| GET | /api/shipments | Get all shipments |
| GET | /api/shipments/{id} | Get specific shipment |
| DELETE | /api/shipments/{id} | Delete shipment |

---

## ✨ Congratulations!

Your Shipment Management System is ready for your FSAD exam!

**What you have:**
- ✅ Spring Boot application
- ✅ JPA with MySQL integration
- ✅ POST endpoint to add shipments
- ✅ PUT endpoint to update shipments
- ✅ GET endpoints to retrieve data
- ✅ DELETE endpoint to remove shipments
- ✅ Proper package structure: `com.klef.fsad.exam`
- ✅ Database: `fsadendexam`
- ✅ All validation rules implemented

Good luck with your exam! 🚀

