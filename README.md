# Inventory Management System

A simple inventory management system built in Java that demonstrates object-oriented programming, file persistence, collections, and basic inventory operations.

## Features

* Add products to inventory
* Remove products from inventory
* Search products by ID
* Update stock quantities
* Display all stored products
* Automatically save inventory data to a file
* Automatically load inventory data on startup
* Generate unique product IDs using UUID

## Technologies

* Java
* Object-Oriented Programming (OOP)
* HashMap
* File I/O (`java.nio.file`)
* Exception Handling
* UUID

## Project Structure

```text
src/
├── Main.java
├── Inventory.java
├── Product.java
└── FileManager.java
```

## Class Responsibilities

### Product

Represents a product stored in the inventory.

Attributes:

* ID
* Name
* Stock
* Price

Methods:

* Increase stock
* Decrease stock
* Convert product to file format
* Getters and setters

---

### Inventory

Manages all products using a HashMap.

Responsibilities:

* Add products
* Remove products
* Find products
* Update stock
* Display inventory

---

### FileManager

Handles data persistence.

Responsibilities:

* Save inventory data to a text file
* Load inventory data from a text file
* Create an empty inventory if no save file exists

## Data Persistence

Inventory data is stored in a text file:

```text
id;name;stock;price
```

Example:

```text
550e8400-e29b-41d4-a716-446655440000;iPhone 17;100;749.65
550e8400-e29b-41d4-a716-446655440001;Apple Watch;30;230.0
```

The inventory is automatically loaded when the application starts and saved again when the application exits.

## Example Workflow

1. Start the application
2. Load existing inventory from file
3. Add or modify products
4. Display updated inventory
5. Save inventory to disk

## Example Output

```text
Successfully loaded inventory.

Inventory after changes:
name= iPhone 17, price=749.65, stock=100
name= Apple Watch, price=230.0, stock=30

Successfully saved inventory.
```

## Learning Objectives

This project was created to practice:

* Object-Oriented Programming
* Java Collections
* Working with HashMaps
* Reading and writing files
* Exception handling
* Data persistence
* Basic software architecture


