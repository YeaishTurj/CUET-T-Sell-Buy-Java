<div align="center">

# CUET T-Sell & Buy

**A JavaFX desktop marketplace for CUET students to buy and sell campus T-shirts.**

Developed for the *Software Development with JAVA* course using JavaFX, JDBC, and MySQL.

[![Java](https://img.shields.io/badge/Java-21%20%7C%2017%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![JavaFX](https://img.shields.io/badge/JavaFX-21-007396?style=flat-square)](https://openjfx.io/)
[![MySQL](https://img.shields.io/badge/MySQL-MariaDB-4479A1?style=flat-square&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.9%2B-C71A36?style=flat-square&logo=apachemaven&logoColor=white)](https://maven.apache.org/)

</div>

---

## Table of Contents

- [Project Goals](#project-goals)
- [Key Features](#key-features)
- [Demo & Screenshots](#demo--screenshots)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Getting Started](#getting-started)
- [Impact](#impact)
- [Summary](#summary)
- [Collaborators](#collaborators)

---

## Project Goals

- Empower CUET students to start small-scale T-shirt businesses with minimal technical barriers
- Provide a structured, user-friendly platform to **browse**, **post**, and **purchase** products
- Foster campus entrepreneurship and strengthen the CUET student community

---

## Key Features

- **CUET Email Authentication:** Registration and login are restricted to official CUET emails to ensure a secure, student-only environment.
- **Seller Dashboard:** Sellers can register their business, manage products, track inventory, and update listings easily.
- **Product Listing & Search:** Buyers can explore a wide range of products, filter by price or arrival date, and find exactly what they need.
- **Direct Buyer-Seller Contact:** Enables direct communication for custom orders or inquiries via phone, WhatsApp, and Facebook links.
- **Image Upload & Product Management:** Support for uploading up to 5 images per product along with descriptions, prices, and stock details.
- **Centralized JDBC + MySQL Backend:** Database credentials are managed in a single `DatabaseConnection` class via environment variables or `db.properties`.

---

## Demo & Screenshots

> **Video Walkthrough:** _Coming soon — add your YouTube demo link here._

> **Preview GIF:** _Add `docs/demo.gif` here after recording._

Screens included in the application:
1. Welcome Page
2. Buyer Sign-In & Registration
3. Product Exploration & Search
4. Seller Sign-In & Dashboard
5. Product Upload, Update, and Deletion

---

## Tech Stack

- **Frontend:** JavaFX 21 (GUI + FXML + ControlsFX)
- **Backend:** Java (JDK 21 default; JDK 17+ compatible), JDBC
- **Database:** MySQL / MariaDB
- **Build Tool:** Apache Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git

---

## Project Structure

```text
CUET-T-Sell-Buy-Java/
├── App/
│   ├── pom.xml                                  # Maven build & JavaFX plugin config
│   ├── db.properties.example                    # Local MySQL credential template
│   └── src/main/
│       ├── java/com/example/app/
│       │   ├── HelloApplication.java            # JavaFX entry point
│       │   ├── SessionData.java                 # Active buyer/seller session state
│       │   ├── WelcomeScreenController.java
│       │   ├── BuyerSignInScreenController.java
│       │   ├── BuyerRegScreenController.java
│       │   ├── BuyerPageController.java
│       │   ├── ItemScreenController.java
│       │   ├── SellerSignInScreenController.java
│       │   ├── SellerRegScreenController.java
│       │   ├── SellerPageController.java
│       │   ├── ProductUploadController.java
│       │   ├── ProductManagementController.java
│       │   ├── ProductUpdateController.java
│       │   ├── customDesign/                    # Product card & catalog view classes
│       │   └── database/
│       │       └── DatabaseConnection.java      # Centralized JDBC connection loader
│       └── resources/
│           ├── assets/                          # Icons & UI images
│           ├── com/example/app/*.fxml           # JavaFX screen layouts
│           ├── css/styles.css                   # Application styling
│           ├── fonts/                           # Custom bundled fonts
│           └── sql/CUET_T_SELL_DB.sql           # MySQL schema dump
└── README.md
```

---

## Database Schema

Schema file: [`App/src/main/resources/sql/CUET_T_SELL_DB.sql`](./App/src/main/resources/sql/CUET_T_SELL_DB.sql) (`CUET_T_SELL_DB`)

| Table     | Key Columns                                                                                     | Purpose                           |
| --------- | ----------------------------------------------------------------------------------------------- | --------------------------------- |
| `buyer`   | `email` (PK), `name`, `password`                                                                | Registered student buyers         |
| `seller`  | `email` (PK), `name`, `password`, `contact`, `w_app`, `facebook_link`                           | Registered campus T-shirt sellers |
| `product` | `product_id` (PK, AI), `seller_email` (FK → `seller`), `product_title`, `quantity`, `price`, `description`, `mainImg` (`LONGBLOB`), `addImg1`–`addImg4` (`LONGBLOB`) | T-shirt listings & images |

---

## Getting Started

### Prerequisites
- **JDK 21** (or **JDK 17+** using the compiler override flag below)
- **Apache Maven 3.9+**
- **MySQL 8** or **MariaDB** (e.g., via XAMPP)

### 1. Database Setup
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

### 2. Configure Database Credentials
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

### 3. Build & Run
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

## Impact

- **Startup Support:** Kickstarts student-led ventures with a simple and professional platform
- **Organized Marketplace:** Eliminates chaos from informal selling through structured listings and management
- **Community Building:** Encourages peer-to-peer interaction and supports entrepreneurship within CUET
- **Better Shopping Experience:** Helps buyers find affordable, creative T-shirts from their own campus community

---

## Summary

**CUET T-Sell & Buy** is more than just a software project — it's a practical tool for empowering student entrepreneurs. With clean architecture, a smooth interface, and centralized backend configuration, the platform is easy to run, demo, and extend.

---

## Collaborators

- [**Mohammad Zia**](https://github.com/zia002)
