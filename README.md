# Food Delivery API

Welcome to my food delivery backend project.

After building my first basic CRUD, I wanted to challenge myself with something way closer to a real-world application. So, I decided to build the core engine of a delivery platform (like iFood or Uber Eats) using Java and Spring Boot. 

Instead of just saving and deleting data, this project forced me to handle complex database relationships and write real server-side business logic.

---

## The Core Concept: Dynamic Calculations & Security

One of the main goals here was ensuring data integrity. When a user checks out, the frontend doesn't send the prices—it only sends the product_id and the quantity. 

Why? Because if the frontend sent the price, a malicious user could alter the payload in Insomnia and buy a $50 pizza for $0.01. 

How my backend handles this safely:
1. The API intercepts the incoming shopping cart array.
2. It loops through the items and fetches the official, live price directly from my PostgreSQL database.
3. It multiplies the official price by the requested quantity.
4. It dynamically sums everything up to generate the secure totalValue before saving the order.

---

## Database Structure

To make this work, I designed three tables that talk to each other using JPA constraints (@ManyToOne):

* Product (tb_products): The restaurant menu items (Name, price, description, and stock).
* Order (tb_orders): The main order receipt, managing the total value, status (PENDING, PREPARING, DELIVERED), and timestamps.
* OrderItem (tb_order_items): The junction table. It locks in the exact price the customer paid at that specific moment, ensuring that if the restaurant changes a pizza price tomorrow, past order receipts stay accurate.

---

## Features & Endpoints

### Menu Catalog (/products)
* POST /products - Add a new item to the menu.
* GET /products - View the entire menu.
* DELETE /products/{id} - Remove an item from the menu.

### Checkout Flow (/orders)
* POST /orders - Receive a shopping cart list, calculate everything securely, and place the order.
* GET /orders - List all past orders for administrative monitoring.

---

## What I Practiced with This Project:
* Relational Databases: Understanding how Foreign Keys work and how to link tables cleanly in Java using Hibernate.
* Defensive Coding: Writing validations to check if a product actually exists before letting the checkout proceed, avoiding system crashes.
* Problem Solving & Debugging: Dealing with real-world compile errors, tracking down misaligned curly braces, fixing PostgreSQL credentials, and managing Git/GitHub straight through IntelliJ.
