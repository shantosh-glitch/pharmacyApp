# PharmaCare

**PharmaCare** is a desktop-based **Pharmacy Management System** developed using **JavaFX and MySQL**. It provides a simple interface for managing medicines, inventory, billing, and pharmacy operations.

The application is designed to help pharmacies maintain medicine records, monitor stock, perform sales transactions, and manage their day-to-day operations digitally.

## ✨ Features

* **Medicine Management**

  * Add new medicines
  * Update medicine details
  * Delete medicine records
  * Search and view medicines
  * Manage medicine quantities and pricing

* **Inventory Management**

  * Track available medicine stock
  * Monitor stock levels
  * Update inventory when medicines are added or sold
  * View medicine information in a structured table

* 🛒 **Billing & Checkout**

  * Select medicines for purchase
  * Specify quantities
  * Calculate transaction totals
  * Complete pharmacy sales through the checkout interface

* 🗄️ **Database Integration**

  * Persistent storage using MySQL
  * JDBC-based database connectivity
  * Dedicated DAO layer for medicine operations

* 🖥️ **Desktop Application**

  * Built with JavaFX
  * Interactive graphical user interface
  * Resizable application window
  * Designed for use on desktop systems

## 🛠️ Technology Stack

| Technology                       | Purpose                      |
| -------------------------------- | ---------------------------- |
| **Java**                         | Core application development |
| **JavaFX**                       | Desktop GUI                  |
| **MySQL**                        | Database                     |
| **JDBC**                         | Database connectivity        |
| **Maven/Java project structure** | Project organization         |
| **VS Code**                      | Development environment      |

## Project Structure

```text
PharmaCare/
│
├── src/
│   └── pharmacy/
│       ├── App.java
│       ├── MainController.java
│       ├── DBConnection.java
│       ├── Medicine.java
│       ├── MedicineDAO.java
│       ├── MedicineDialog.java
│       └── CheckoutDialog.java
│
├── lib/
│   ├── javafx-base.jar
│   ├── javafx-controls.jar
│   ├── javafx-fxml.jar
│   ├── javafx-graphics.jar
│   ├── javafx-media.jar
│   ├── javafx-swing.jar
│   ├── javafx-web.jar
│   └── mysql-connector-j-9.6.0.jar
│
├── bin/
│   └── pharmacy/
│
├── .vscode/
├── run.bat
├── Git.code-workspace
└── LICENSE.md
```

##  Application Architecture

PharmaCare follows a simple layered structure:

```text
                ┌──────────────────────┐
                │      JavaFX UI       │
                │   MainController     │
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │   Application Logic  │
                │ Medicine / Checkout  │
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │    MedicineDAO       │
                │  Database Operations │
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │        MySQL         │
                │   Pharmacy Database  │
                └──────────────────────┘
```

The main application starts through `App.java`, which creates the JavaFX window and loads `MainController`. Database connectivity is handled separately through `DBConnection`, while medicine-related database operations are handled through `MedicineDAO`.

## 📋 Requirements

Before running PharmaCare, make sure you have:

* **Java JDK 17 or later**
* **JavaFX SDK**
* **MySQL Server**
* **MySQL Connector/J**
* A Windows system if using the included `run.bat`

##  Database Setup

1. Install and start **MySQL Server**.

2. Create a database for PharmaCare:

```sql
CREATE DATABASE pharmacare;
```

3. Configure the database connection in:

```text
src/pharmacy/DBConnection.java
```

4. Update the following values according to your MySQL installation:

```text
Database URL
Username
Password
```

5. Create the required medicine table according to the fields used by the application.

## 🚀 Running the Application

### Option 1 — Windows

The repository includes a `run.bat` file for launching the application.

```bat
run.bat
```

### Option 2 — From VS Code

Open the project in VS Code and make sure the Java extension and JavaFX configuration are available.

The project workspace is configured with:

```text
Source Path: src
Output Path: bin
Referenced Libraries: lib/**/*.jar
```

Then run:

```text
src/pharmacy/App.java
```

The application launches a JavaFX window titled:

```text
PharmaCare — Pharmacy Management System
```

## Application

The application provides a desktop interface for managing pharmacy operations, with the main interface handling medicine records and checkout functionality.

> Add screenshots here to showcase the application UI.

Example:

```markdown
## 📸 Screenshots

### Main Dashboard
![Main Dashboard](screenshots/dashboard.png)

### Medicine Management
![Medicine Management](screenshots/medicine-management.png)

### Checkout
![Checkout](screenshots/checkout.png)
```

## Key Components

### `App.java`

The entry point of the application. It initializes the JavaFX application and displays the main PharmaCare interface.

### `MainController.java`

Controls the primary application interface and handles interactions with the medicine management functionality.

### `Medicine.java`

Represents the medicine data model used throughout the application.

### `MedicineDAO.java`

Handles database operations related to medicine records.

### `DBConnection.java`

Manages the connection between the Java application and the MySQL database.

### `MedicineDialog.java`

Provides the interface for adding or modifying medicine information.

### `CheckoutDialog.java`

Handles the checkout and sales process.

## Project Objectives

* Digitize basic pharmacy management operations
* Reduce manual inventory management
* Maintain medicine records in a centralized database
* Simplify medicine search and stock management
* Provide an easy-to-use billing interface
* Demonstrate integration between JavaFX and MySQL

## Future Enhancements

Possible improvements include:

* 👤 User authentication and role-based access
* 📊 Sales and inventory reports
* ⚠️ Low-stock notifications
* ⏳ Medicine expiry-date alerts
* 🧾 Invoice generation and printing
* 📈 Sales analytics dashboard
* 🔍 Advanced medicine search and filtering
* 📷 Barcode scanning
* 💾 Automated database backup
* ☁️ Cloud-based database support

## License

This project is licensed under the **MIT License**.

See [LICENSE.md](LICENSE.md) for more information.

## 👨‍💻 Author

**Shantosh S**

GitHub: [@shantosh-glitch](https://github.com/shantosh-glitch)

## Project

If you find this project useful, consider giving it a ⭐ on GitHub.


