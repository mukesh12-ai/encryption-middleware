# 🔐 Encryption Middleware API

A lightweight Spring Boot middleware service that encrypts and decrypts sensitive transaction payloads before they are sent over APIs.  
It uses modern cryptography standards and can be easily integrated into microservices or backend systems.

---

## 🚀 Features

- AES encryption/decryption for payload security
- Simple REST API endpoints for encrypt/decrypt operations
- Dockerized setup for quick deployment
- Configurable secret keys and algorithms
- Example integration with transaction payload model

---

## 🧰 Tech Stack

- Java 17
- Spring Boot 3.x
- Maven
- (Optional) Docker
- Lombok

---

## 📂 Project Structure

encryption-middleware/
├── src/
│ ├── main/
│ │ ├── java/com/example/encryption/
│ │ │ ├── controller/
│ │ │ ├── model/
│ │ │ ├── service/
│ │ │ └── util/
│ ├── test/
│ │ └── java/com/example/encryption/
├── target/
├── pom.xml
├── Dockerfile
└── README.md

yaml
Copy code

---

## ⚙️ Setup (Without Docker)

### Prerequisites
- Java 17 installed
- Maven installed and configured in PATH

### Steps
1. Clone this repository:
   ```bash
   git clone https://github.com/<your-username>/encryption-middleware.git
   cd encryption-middleware
Build the project:

bash
Copy code
mvn clean package -DskipTests
Run the application:

bash
Copy code
java -jar target/encryption-middleware-1.0.0.jar
Open your browser or Postman:

arduino
Copy code
http://localhost:8080
🐳 Setup (With Docker)
Prerequisites
Docker Desktop installed and running

Steps
Build the Docker image:

bash
Copy code
docker build -t encryption-middleware .
Run the container:

bash
Copy code
docker run -p 8080:8080 encryption-middleware
Access the API at:

arduino
Copy code
http://localhost:8080
🔑 Key Generation
The encryption key can be generated securely using Java or OpenSSL.
Example (Java-based):

java
Copy code
KeyGenerator keyGen = KeyGenerator.getInstance("AES");
keyGen.init(256);
SecretKey secretKey = keyGen.generateKey();
System.out.println(Base64.getEncoder().encodeToString(secretKey.getEncoded()));
Copy the generated Base64 key and store it securely (e.g., in .env or system environment variable).

🧠 API Examples
Encrypt Payload
POST /api/encrypt

Request:

json
Copy code
{
"transactionId": "T1001",
"amount": 250.75,
"currency": "USD",
"merchantId": "M001",
"customer": {
"name": "John Doe",
"mobile": "9876543210"
}
}
Response:

json
Copy code
{
"encryptedData": "DFA#2390DASF234A..."
}
Decrypt Payload
POST /api/decrypt

Request:

json
Copy code
{
"encryptedData": "DFA#2390DASF234A..."
}
Response:

json
Copy code
{
"transactionId": "T1001",
"amount": 250.75,
"currency": "USD",
"merchantId": "M001",
"customer": {
"name": "John Doe",
"mobile": "9876543210"
}
}
🔒 Security Explanation
Uses AES symmetric encryption (256-bit key length).

Secret key is not hardcoded — should be passed via environment variables or config file.

Sensitive customer data is encrypted before transmitting over the network.

Decryption happens only within secure backend services.

🧑‍💻 Author
Mukesh Singh
📧 [mukeshsingh2212000@gmail.com]
🌐 https://github.com/mukesh12-ai