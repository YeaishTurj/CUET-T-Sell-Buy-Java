## CUET T-Sell & Buy

**CUET T-Sell & Buy** is a Java-based desktop platform designed to help students at **Chittagong University of Engineering & Technology (CUET)** easily **buy and sell T-shirts**. Developed as part of our *Software Development with JAVA* course, this project applies real-world software engineering concepts such as **object-oriented programming**, **modular design**, and **database integration**, providing students with a streamlined and secure on-campus marketplace.

---

### 🎯 Project Goals

- Empower CUET students to start small-scale T-shirt businesses with minimal technical barriers
- Provide a structured, user-friendly platform to **browse**, **post**, and **purchase** products
- Foster campus entrepreneurship and strengthen the CUET student community

---

### 🌟 Key Features

- **CUET Email Authentication**  
  Registration and login are restricted to official CUET emails to ensure a secure, student-only environment

- **Seller Dashboard**  
  Sellers can register their business, manage products, track inventory, and update listings easily

- **Product Listing & Search**  
  Buyers can explore a wide range of products, filter by price or arrival date, and find exactly what they need

- **Direct Buyer-Seller Messaging**  
  Enables communication for custom orders or inquiries through built-in messaging

- **Image Upload & Product Management**  
  Support for adding images, descriptions, prices, and stock details with an intuitive interface

- **Centralized JDBC + MySQL Backend**  
  Database connections are configured once in `DatabaseConnection` via environment variables or `db.properties`

---

### 🛠 Tech Stack

- **Frontend:** JavaFX 21 (GUI + FXML + ControlsFX)
- **Backend:** Java, JDBC
- **Database:** MySQL / MariaDB
- **Build Tool:** Apache Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git

---

### 🎥 Demo & Screenshots

> **Video Walkthrough:** _Coming soon — add your YouTube demo link here._

> **Preview GIF:** _Add `docs/demo.gif` here after recording._

Screens included in the application:
1. Welcome Page
2. Buyer Sign-In & Registration
3. Product Exploration & Search
4. Seller Sign-In & Dashboard
5. Product Upload, Update, and Deletion

---

### 🚀 Getting Started

#### Prerequisites
- **JDK 21** (or JDK 17+ using compiler flags below)
- **Apache Maven 3.9+**
- **MySQL 8** or **MariaDB** (e.g., via XAMPP)

#### 1. Database Setup
1. Create a database named `CUET_T_SELL_DB`.
2. Import the schema dump:
   ```bash
   mysql -u root -p CUET_T_SELL_DB < App/src/main/resources/sql/CUET_T_SELL_DB.sql
   ```
3. Because product images are stored as `LONGBLOB`, increase `max_allowed_packet` in your MySQL config (`my.ini` / `my.cnf`, e.g., `/opt/lampp/etc/my.cnf` for XAMPP):
   ```ini
   [mysqld]
   max_allowed_packet = 16M
   ```
   Restart MySQL and verify with `SHOW VARIABLES LIKE 'max_allowed_packet';`.

#### 2. Configure Database Credentials
Copy the example properties file and update your local credentials (never commit `db.properties`):
```bash
cp App/db.properties.example App/db.properties
```
```properties
db.url=jdbc:mysql://localhost:3306/CUET_T_SELL_DB
db.user=root
db.password=
```
You can also override any value with environment variables: `DB_URL`, `DB_USER`, `DB_PASSWORD`.

#### 3. Build & Run
```bash
cd App
mvn clean javafx:run
```
On JDK 17, compile with:
```bash
cd App
mvn clean compile -Dmaven.compiler.source=17 -Dmaven.compiler.target=17
```

---

### 📌 Impact

- **Startup Support:** Kickstarts student-led ventures with a simple and professional platform
- **Organized Marketplace:** Eliminates chaos from informal selling through structured listings and management
- **Community Building:** Encourages peer-to-peer interaction and supports entrepreneurship within CUET
- **Better Shopping Experience:** Helps buyers find affordable, creative T-shirts from their own campus community

---

### 📋 Summary

**CUET T-Sell & Buy** is more than just a software project—it's a practical tool for empowering student entrepreneurs. With clean architecture, a smooth interface, and centralized backend configuration, the platform is easy to run, demo, and extend.

---

## 👥 Collaborators

- [**Mohammad Zia**](https://github.com/zia002)
