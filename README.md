
SmartKart is a Java retail management simulation that demonstrates core object-oriented programming concepts including abstraction, inheritance, interfaces, and polymorphism.

Features
  Manage store inventory
  Add and remove items from a shopping cart
  Checkout system with automatic tax calculation
  Product return system
  Inventory loaded from a TSV file
  Input validation and error handling

Product Types
  Electronics – includes brand and supports returns
  Clothing – includes size and material and supports returns
  Groceries – includes shelf life and cannot be returned

Key Classes
  Product (abstract class) – base class for all products
  Returnable (interface) – defines return rules for eligible products
  StoreManager – manages inventory, cart operations, and returns
  CartItem – tracks items added to the shopping cart

This project highlights clean system design by separating product types, return logic, and store management functionality.
