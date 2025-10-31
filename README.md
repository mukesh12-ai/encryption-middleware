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
🔹 1. Encrypt Payload

Endpoint:

POST /api/encrypt


Description:
Encrypts a transaction payload using AES (for the data) and RSA (for encrypting the AES key).
Returns the encrypted payload, AES key (RSA-encrypted), and IV (Initialization Vector).

🧾 Request Example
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

✅ Successful Response Example
{
  "status": "SUCCESS",
  "encryptedData": "dY8t3JjZK6b3sdfx2W5mFWi3tN...",
  "encryptedKey": "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8A...",
  "iv": "A7Bx6vB8D3VHgkZm"
}


Explanation of Fields:

Field	Description
status	Indicates if encryption succeeded.
encryptedData	The AES-encrypted JSON payload.
encryptedKey	The AES key encrypted using RSA public key.
iv	Base64-encoded Initialization Vector used for AES-GCM.
🔹 2. Decrypt Payload

Endpoint:

POST /api/decrypt


Description:
Decrypts the provided encrypted payload using the RSA private key and AES key.
Returns the original transaction payload as a stringified JSON object.

🧾 Request Example
{
  "encryptedData": "dY8t3JjZK6b3sdfx2W5mFWi3tN...",
  "encryptedKey": "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8A...",
  "iv": "A7Bx6vB8D3VHgkZm"
}

✅ Successful Response Example
{
  "status": "SUCCESS",
  "decryptedData": "{\"transactionId\":\"T1001\",\"amount\":250.75,\"currency\":\"USD\",\"merchantId\":\"M001\",\"customer\":{\"name\":\"John Doe\",\"mobile\":\"9876543210\"}}"
}


Explanation of Fields:

Field	Description
status	SUCCESS if decryption completed successfully, otherwise ERROR.
decryptedData	A stringified JSON payload containing the original transaction data.
⚠️ Error Example (Tampered or Invalid Data)
{
  "status": "ERROR",
  "message": "Tampering detected: AES-GCM authentication failed."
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
