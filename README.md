## Simple Warehouse Management Application
The Warehouse Application is a desktop-based inventory management system developed using Java and MySQL. The application implements Object-Oriented Programming (OOP) principles to model key domain entities—such as Item, Supplier, User, and Transaction—as independent classes.

It also organizes the application structure into clearly separated modules, each responsible for specific functions, including the user interface, business logic, and data access layers. This modular design improves maintainability, scalability, and readability of the system.

Below is the detailed breakdown of the OOP concepts applied in this project:

# 🧩 1. Tech Stack (Technology Used)
##  Programming Language
- Java SE (JDK 18)
- Used for building GUI, business logic, and OOP architecture
## Framework / IDE
- NetBeans IDE
- Used for UI (Java Swing), code organization, and project management
## Database
- MySQL
- Data stored in tables: items, suppliers, users, stock, categories, transactions
## Connectivity
- JDBC (Java Database Connectivity)
- MySQL Connector: com.mysql.cj.jdbc.Driver
## UI/UX
- Java Swing
- Used for forms, dialogs, tables, and user interaction
## Architecture Pattern
- MVC Architecture (Model–View–Controller)

# 🧱 2. System Architecture (Flow & Structure)
## 🔹 Model Layer
- Contains pure OOP classes such as:
- Barang
- Supplier
- User
- Transaksi
- Kategori
- Stok
Each class represents one table in the database.

## 🔹 Controller Layer
Responsible for:
- CRUD logic
- Database operations
- Input validation
- Business rules
Example:
- BarangController
- SupplierController
- UserController

## 🔹 Database Layer
Handles:
- Connection
- Queries
- Prepared statements
- Error handling

## 🔹 View Layer (UI)
Contains:
- FormBarang
- FormSupplier
- FormStok
- LoginForm
- Dashboard

# 🧩 3. Full OOP Implementation Breakdown
## 🔹 1. Encapsulation 
Each main module—such as:
- Item (Barang)
- Supplier
- Stock
- Transaction
- User
is implemented as a separate class, allowing clear separation of concerns.
## How I applied encapsulation:
- Class attributes are declared as private
- Data is accessed and modified only through getter and setter methods
- Prevents unauthorized modifications and improves data integrity

Example:
```php
java

private String namaBarang;
private int stok;

public String getNamaBarang() { return namaBarang; }
public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
```
This ensures controlled access to internal class data.

## 🔹 2. Inheritance
I used inheritance to eliminate code duplication and make the application structure more modular.
Examples of usage:
- A base class (e.g., Entity, User) contains shared attributes and functions
- Derived classes extend the parent class to add specific functionality (e.g., AdminUser, OperatorUser, other entities)

##Benefits:
- Cleaner code structure
- Easy expansion of features
- Shared logic reused across multiple modules

## 🔹 3. Polymorphism

Polymorphism is implemented through method overriding, especially in areas where different entities share similar behavior but require different implementations.
For example:
- CRUD methods (insert(), update(), delete()) follow the same structure
but are executed differently depending on the entity (Item, Supplier, Stock, etc.)

##  Why this is important:
- Increases code flexibility
- Allows objects with the same interface to behave differently
- Makes the system easier to extend

## 🔹 4. Abstraction
I separated core logic from implementation details by using abstract classes and interfaces.

## How abstraction is used:
- Abstract classes define general CRUD templates
- Child classes implement the specific details for each database table
- Interface patterns are used for modules like transactions and reporting
## Result:
The system becomes easier to understand, modify, and scale.

## 🔹 5. Database Integration (MySQL + JDBC)
Beyond OOP, this project includes full database integration using JDBC.

## Implemented features:

## JDBC Connection

Using the driver:
```php
com.mysql.cj.jdbc.Driver
```

## CRUD Operations
Performed on:
- Items (barang)
- Suppliers
- Stock
- Users

## Prepared Statements
To avoid SQL injection and ensure secure operations.

## Error Handling
Ensures the application can handle invalid input and connection issues gracefully.


Professional development structure
