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

- [What Problem It Solves](#what-problem-it-solves)
- [Main Workflow](#main-workflow)
- [Key Features & Roles](#key-features--roles)
- [Demo & Screenshots](#demo--screenshots)
- [Architecture & Tech Stack](#architecture--tech-stack)
- [Repository Structure](#repository-structure)
- [Database Schema](#database-schema)
- [Getting Started](#getting-started)
- [Available Scripts & Verification](#available-scripts--verification)
- [Security Notes](#security-notes)
- [Collaborators](#collaborators)

---

## What Problem It Solves

Student-run campus T-shirt ventures often rely on informal chat threads that make tracking stock, prices, and product photos difficult. CUET T-Sell & Buy provides a structured desktop marketplace built on three pillars:

1. **Campus-Only Access**: Registration and sign-in are restricted to official CUET email addresses.
2. **Organized Storefronts**: Sellers manage descriptions, pricing, stock quantities, and up to 5 images per listing in one dashboard.
3. **Centralized JDBC Configuration**: Database credentials live in one `DatabaseConnection` loader driven by environment variables or `db.properties`.

---

## Main Workflow

```text
Welcome Screen
 ↓
Select Buyer or Seller
 ↓
Register / Sign In (CUET Email)
 ↓
Buyer: Browse, Filter & Contact Seller  |  Seller: Upload, Update & Manage Stock
 ↓
Direct Order Coordination (Phone / WhatsApp / Facebook)
```

---

## Key Features & Roles

### Roles
- **`BUYER`**: Registers with a CUET email, browses T-shirt listings, filters by price or arrival date, inspects multi-image product views, and contacts sellers directly.
- **`SELLER`**: Registers a campus shop, uploads listings with up to 5 images (`LONGBLOB`), tracks stock quantities, and updates or deletes products.

### Core Features
- Direct buyer-seller contact via phone, WhatsApp, and Facebook links
- Up to 5 product images stored and retrieved via MySQL `LONGBLOB`
- Centralized JDBC connection management via `DatabaseConnection.connect()`
- Custom JavaFX styling with bundled fonts and FXML layouts

---

## Demo & Screenshots

Click the preview below to watch the full **1080p HD walkthrough (`37s`)** covering Buyer sign-in, T-shirt catalog search, product details with MySQL `LONGBLOB` images, and Seller inventory management & upload.

<div align="center">
  <a href="cuet_tsell_buy_walkthrough.mp4">
    <img src="docs/demo.gif" alt="CUET T-Sell & Buy End-to-End Product Walkthrough Preview" width="900" />
  </a>
  <p>
    <a href="cuet_tsell_buy_walkthrough.mp4"><strong>▶️ Watch Full 1080p HD Walkthrough (37s MP4)</strong></a>
  </p>
</div>

<details>
<summary><strong>📸 View Key Screenshots</strong></summary>

<br />

<table>
  <tr>
    <td align="center" width="50%">
      <img src="docs/assets/screen-buyer-dashboard.png" alt="Buyer Dashboard" />
      <br />
      <strong>01. Buyer Dashboard</strong><br />
      <sub>Campus-verified buyer profile with quick access to Explore Products</sub>
    </td>
    <td align="center" width="50%">
      <img src="docs/assets/screen-catalog.png" alt="T-Shirt Catalog Grid" />
      <br />
      <strong>02. T-Shirt Catalog & Search</strong><br />
      <sub>Searchable product grid powered by MySQL LONGBLOB images</sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="docs/assets/screen-details.png" alt="T-Shirt Details and Seller Contact" />
      <br />
      <strong>03. Product Details & Contact</strong><br />
      <sub>Multi-image carousel, stock count & direct phone/WhatsApp/Facebook links</sub>
    </td>
    <td align="center" width="50%">
      <img src="docs/assets/screen-seller-inventory.png" alt="Seller Product Management Table" />
      <br />
      <strong>04. Seller Product Management</strong><br />
      <sub>Manage live stock quantities, pricing & product listings</sub>
    </td>
  </tr>
</table>

</details>

---

## Architecture & Tech Stack

- **Desktop Client**: JavaFX 21 with FXML views, custom CSS styling, and ControlsFX components.
- **Data Access**: Plain JDBC through a centralized `DatabaseConnection` utility loading credentials from environment variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`) or `App/db.properties`.
- **Database**: MySQL 8 / MariaDB relational schema storing buyers, sellers, and binary product images.

| Technology | Version          | Purpose                            |
| ---------- | ---------------- | ---------------------------------- |
| Java       | 21 (17+ compat.) | Application runtime & language     |
| JavaFX     | 21               | Desktop GUI, FXML & ControlsFX     |
| JDBC       | —                | MySQL database connectivity        |
| MySQL      | 8 / MariaDB      | Relational storage & image BLOBs   |
| Maven      | 3.9+             | Build & dependency management      |

---

## Repository Structure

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

| Table     | Key Columns                                                                                                                                                            | Purpose                           |
| --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------- |
| `buyer`   | `email` (PK), `name`, `password`                                                                                                                                       | Registered student buyers         |
| `seller`  | `email` (PK), `name`, `password`, `contact`, `w_app`, `facebook_link`                                                                                                  | Registered campus T-shirt sellers |
| `product` | `product_id` (PK, AI), `seller_email` (FK → `seller`), `product_title`, `quantity`, `price`, `description`, `mainImg` (`LONGBLOB`), `addImg1`–`addImg4` (`LONGBLOB`) | T-shirt listings & images         |

---

## Getting Started

### Prerequisites
- **JDK 21** (or **JDK 17+** using the compiler override flag below)
- **Apache Maven 3.9+**
- **MySQL 8** or **MariaDB** (e.g., via XAMPP)

### 1. Clone the Repository

```bash
git clone https://github.com/YeaishTurj/CUET-T-Sell-Buy-Java.git
cd CUET-T-Sell-Buy-Java
```

### 2. Database Setup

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

### 3. Configure Database Credentials

Copy the template and update your local credentials (never commit `db.properties`):

```bash
cp App/db.properties.example App/db.properties
```

```properties
db.url=jdbc:mysql://localhost:3306/CUET_T_SELL_DB
db.user=root
db.password=
```

Any value can also be overridden via environment variables: `DB_URL`, `DB_USER`, `DB_PASSWORD`.

### 4. Run Locally

```bash
cd App
mvn clean javafx:run
```

---

## Available Scripts & Verification

| Command                                                                  | Description                                  |
| ------------------------------------------------------------------------ | -------------------------------------------- |
| `cd App && mvn clean javafx:run`                                         | Compile and launch the JavaFX desktop app    |
| `cd App && mvn clean compile`                                            | Compile project using JDK 21                 |
| `cd App && mvn clean compile -Dmaven.compiler.source=17 -Dmaven.compiler.target=17` | Compile on JDK 17 using compatibility flags  |

---

## Security Notes

- **Secret Protection**: `App/db.properties` is gitignored — keep real database credentials in `db.properties` or environment variables only.
- **Single Connection Boundary**: All controllers acquire connections via `DatabaseConnection.connect()` instead of hardcoding credentials.
- **Note on Course Scope**: As a university JavaFX course project, it is intended for local desktop execution rather than direct public internet deployment.

---

## Collaborators

- [**Mohammad Zia**](https://github.com/zia002)

---

<div align="center">

Built with Java · JavaFX · JDBC · MySQL

</div>
