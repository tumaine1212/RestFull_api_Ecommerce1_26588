# E-Commerce Product API - CRUD Operations

A Spring Boot RESTful API for managing products in an e-commerce system. This project implements full **CRUD** (Create, Read, Update, Delete) operations for product management.

## 📋 Assignment Focus

This implementation covers the remaining operations for obtaining a full CRUD for e-commerce:

| Operation | HTTP Method | Endpoint | Status |
|-----------|-------------|----------|--------|
| **View All Products** | GET | `/api/products` | ✅ Implemented |
| **View Product by ID** | GET | `/api/products/{id}` | ✅ Implemented |
| **Update Product** | PUT | `/api/products/{id}` | ✅ Implemented |
| **Delete Product** | DELETE | `/api/products/{id}` | ✅ Implemented |

---

## 🚀 Getting Started

### Prerequisites
- Java 21+
- Maven 3.6+

### Running the Application

```bash
cd question4-product-api
mvn spring-boot:run
```

The API will start at: `http://localhost:8080`

---

## 📖 API Endpoints

### 1. View Operations (READ)

#### Get All Products
```http
GET /api/products
```

**Response:**
```json
[
  {
    "productId": 1,
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "category": "Electronics",
    "stockQuantity": 50,
    "brand": "Dell"
  },
  {
    "productId": 2,
    "name": "Smartphone",
    "description": "Latest smartphone with great camera",
    "price": 699.99,
    "category": "Electronics",
    "stockQuantity": 100,
    "brand": "Samsung"
  }
]
```

#### Get Product by ID
```http
GET /api/products/{id}
```

**Example:**
```http
GET /api/products/1
```

**Response:**
```json
{
  "productId": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "category": "Electronics",
  "stockQuantity": 50,
  "brand": "Dell"
}
```
![alt text](<../WEB TECH/GET.png>)

---

### 2. Update Operation (UPDATE)

#### Update an Existing Product
```http
PUT /api/products/{id}
Content-Type: application/json
```

**Example Request:**
```http
PUT /api/products/1
Content-Type: application/json

{
  "name": "Laptop Pro",
  "description": "Ultra high-performance laptop",
  "price": 1299.99,
  "category": "Electronics",
  "stockQuantity": 30,
  "brand": "Dell"
}
```

**Response:**
```json
{
  "productId": 1,
  "name": "Laptop Pro",
  "description": "Ultra high-performance laptop",
  "price": 1299.99,
  "category": "Electronics",
  "stockQuantity": 30,
  "brand": "Dell"
}

!
WEB TECH/PUT.png
WEB TECH/POST.png
---

### 3. Delete Operation (DELETE)

#### Delete a Product
```http
DELETE /api/products/{id}

WEB TECH/DELETE.png
```

**Example:**
```http
DELETE /api/products/3
---

## 🧪 Testing the API

### Using cURL

```bash
# View all products
curl http://localhost:8080/api/products

# View product by ID
curl http://localhost:8080/api/products/1

# Update a product
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Laptop Pro\",\"price\":1299.99,\"category\":\"Electronics\",\"stockQuantity\":30,\"brand\":\"Dell\"}"

# Delete a product
curl -X DELETE http://localhost:8080/api/products/3
```

### Using Postman and browser to display view

1. Import the endpoints above into Postman
2. Set the request method and URL
3. For UPDATE: Set body type to `raw` and `JSON`, then add your product data
4. Click **Send**
5. the view in postman:
![alt text](<../WEB TECH/view in postman.png>)

6. the view in browser:
![alt text](<../WEB TECH/view in browser.png>)



---

## 📁 Project Structure

```
question4-product-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/question4_product_api/
│   │   │       ├── Question4ProductApiApplication.java
│   │   │       ├── controller/
│   │   │       │   └── ProductController.java    # CRUD endpoints
│   │   │       └── model/
│   │   │           └── Product.java              # Product entity
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/.../Question4ProductApiApplicationTests.java
├── pom.xml
└── README.md
```

---

## 🔧 Technology Stack

- **Java 21**
- **Spring Boot 4.0.2**
- **Spring Web MVC**
- **Maven**
- **In-Memory Storage** (ConcurrentHashMap)

---

## 📝 Notes

- Data is stored in-memory (ConcurrentHashMap) - data will be lost on application restart
- The API includes 3 sample products on startup
- CORS is enabled for all origins (`*`) for testing purposes
- All responses are in JSON format

---

## 👤 Author

**Tumayine desire 26588 **

GitHub: [tumaine1212](https://github.com/tumaine1212)

---

## 📄 License

This project is created for educational purposes.
