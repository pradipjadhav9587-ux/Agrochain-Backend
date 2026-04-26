🌾 Agrochain Backend
📌 Overview

Agrochain is a blockchain-inspired backend system designed to ensure transparency and traceability in the agricultural supply chain. It tracks products from farmers to consumers and NGOs using secure and immutable data records.

🚀 Features
Role-based authentication (Farmer, Consumer, NGO, Admin) using JWT
Product lifecycle tracking (Farm → Consumer → NGO)
Blockchain-like data structure with hash linking
Data integrity validation for secure transactions
RESTful APIs for all operations
QR-based tracking support (conceptual)
🛠️ Tech Stack
Java
Spring Boot
Spring Security (JWT)
PostgreSQL
JPA / Hibernate
🔐 Authentication
Secure login and registration
JWT token-based authorization
Role-based access control
⛓️ Blockchain Logic
Each transaction stored as a block
Blocks connected using hash values
Ensures tamper-proof data tracking


📂 API Modules
Auth Controller (Login/Register)
Farmer Controller
Consumer Controller
NGO Controller
Admin Controller

⚙️ Setup & Run
Clone the repository
Configure PostgreSQL database
Update application.properties
Run the Spring Boot application

🚧 Challenges Faced
Implementing hash-based block linking
Managing JWT authentication with multiple roles
Ensuring data consistency across transactions


📈 Future Improvements
Frontend integration
Real blockchain integration (Ethereum/Hyperledger)
Deployment on cloud (AWS/Render)
API documentation (Swagger)
