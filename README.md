# Custom Java HTTP Server (Without Frameworks)

## 📌 Overview
This project is a custom-built HTTP server developed using **core Java only**, without using any web frameworks like Spring or libraries like Netty.  
It demonstrates a deep understanding of **how HTTP works internally**, including request parsing, multipart file uploads, socket handling, and database interaction.

The server supports:
- Handling raw HTTP requests
- Image upload using multipart/form-data
- Storing images in MySQL database
- Fetching images as Base64 JSON responses
- Multithreaded client handling

---

## 🚀 Features
- Pure Java HTTP server (no frameworks)
- Socket-based client-server communication
- Multithreaded request handling
- Image upload via POST request
- MySQL database integration
- JSON response generation
- CORS-enabled responses
- REST-like endpoints

---

## 🧠 Concepts Used
- Java Socket Programming
- HTTP Protocol (Headers, Methods, Status Codes)
- Multithreading
- Multipart/Form-Data parsing
- JDBC (MySQL)
- Base64 Encoding
- Exception Handling
- InputStream / OutputStream

---

## 🛠 Technologies Used
- Java (JDK 8 or higher)
- MySQL
- JDBC
- TCP Sockets
- HTTP/1.1

---

## 📂 Project Structure

src/
├── Main.java # Entry point
├── CustomHttpServer.java # Server initialization
├── HandleClientRequest.java # Thread-based request handler
├── HelperClass.java # Image processing & DB logic
├── ResponseClass.java # HTTP response utilities
README.md


---

## 🌐 Supported Endpoints

### 1️⃣ Health Check

GET /alive

**Response**

true


---

### 2️⃣ Upload Image

POST /upload

**Content-Type**

multipart/form-data


**Description**
- Accepts an image file
- Extracts image bytes manually
- Stores image in MySQL database

---

### 3️⃣ Fetch Images

GET /image


**Response**
```json
[
  {
    "id": 1,
    "imageName": "sample.png",
    "imageData": "BASE64_ENCODED_STRING"
  }
]

⚙️ How to Run the Project
1️⃣ Prerequisites

    Java JDK 8+

    MySQL installed and running

    IDE or terminal

2️⃣ Database Setup

CREATE DATABASE custom_javahttp_server;

USE custom_javahttp_server;

CREATE TABLE image_db (
    id INT AUTO_INCREMENT PRIMARY KEY,
    imagename VARCHAR(255),
    imagedata LONGBLOB
);

Update DB credentials in HelperClass.java:

static final String url = "jdbc:mysql://localhost:3306/custom_javahttp_server";
static final String userName = "root";
static final String password = "your_password";

3️⃣ Compile the Project

javac *.java

4️⃣ Run the Server

java Main

Server will start on:

Port 10000

📸 Sample Output

Server Running on Port: 10000
Client connected
HEADERS:
POST /upload HTTP/1.1

🔮 Future Enhancements

    Proper HTTP response headers (Content-Length)

    Chunked transfer encoding

    File system storage option

    Authentication support

    Better request parsing

    REST API routing engine

🎯 Why This Project is Strong

    Shows low-level understanding of HTTP

    No framework dependency

    Demonstrates backend fundamentals

    Excellent for Zoho / product-based company interviews

👨‍💻 Author

Prasanna Harish
📜 License

This project is open-source and free to use for learning purposes.
