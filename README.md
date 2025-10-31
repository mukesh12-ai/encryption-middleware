🔐 Encryption Middleware API

A lightweight Spring Boot middleware service for encrypting and decrypting sensitive transaction payloads before transmission.
It implements AES encryption, providing seamless integration for secure communication between backend systems or microservices.

🚀 Features

🔒 AES-256 encryption & decryption for data security

🌐 RESTful API endpoints for easy integration

⚙️ Configurable secret keys and algorithms

🧱 Example transaction payload structure included

🐳 Docker support for fast deployment

🧰 Tech Stack

Java 17

Spring Boot 3.x

Maven

Lombok

(Optional) Docker

📂 Project Structure
encryption-middleware/
├── src/
│   ├── main/
│   │   ├── java/com/example/encryption/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── service/
│   │   │   └── util/
│   └── test/
│       └── java/com/example/encryption/
│
├── target/
├── pom.xml
├── Dockerfile
└── README.md

⚙️ Setup (Without Docker)
🧾 Prerequisites

Java 17 or higher

Maven installed and added to system PATH

🪜 Steps

Clone the repository

git clone https://github.com/mukesh12-ai/encryption-middleware.git
cd encryption-middleware


Build the project

mvn clean package -DskipTests


Run the application

java -jar target/encryption-middleware-1.0.0.jar


Access the API at →
👉 http://localhost:8080

🐳 Setup (With Docker)
🧾 Prerequisites

Docker Desktop installed and running

🪜 Steps

Build the Docker image

docker build -t encryption-middleware .


Run the container

docker run -p 8080:8080 encryption-middleware


Access the API at →
👉 http://localhost:8080

🔑 Key Generation

Generate an AES-256 secret key using Java:

KeyGenerator keyGen = KeyGenerator.getInstance("AES");
keyGen.init(256);
SecretKey secretKey = keyGen.generateKey();
System.out.println(Base64.getEncoder().encodeToString(secretKey.getEncoded()));


Store the generated Base64 key securely (for example, in a .env file or environment variable).
Never commit keys to source control.

🧠 API Examples
🔹 Encrypt Payload

Endpoint: POST /api/encrypt

Request:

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

{
  "encryptedData": "DFA#2390DASF234A..."
}

🔹 Decrypt Payload

Endpoint: POST /api/decrypt

Request:

{
  "encryptedData": "DFA#2390DASF234A..."
}


Response:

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

🔒 Security Notes

Implements AES symmetric encryption (256-bit key length).

Secret keys should be configured via environment variables or secure config files.

Sensitive fields (like customer data) are encrypted before transmission.

Decryption happens only on trusted backend services.

Always deploy over HTTPS in production.

👨‍💻 Author

Mukesh Singh
📧 mukeshsingh2212000@gmail.com

🌐 GitHub: mukesh12-ai
