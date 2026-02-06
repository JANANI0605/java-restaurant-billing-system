# Restaurant Billing System

A Java-based restaurant management and billing application with a graphical user interface (GUI) for managing customer orders and generating bills.

## Project Overview

This restaurant billing system is designed to simplify order management and bill generation in a restaurant environment. It provides an intuitive GUI for staff to create orders, manage customers, and generate itemized bills.

## Features

- **Customer Management**: Create and manage customer information with name and contact details
- **Menu Management**: Predefined menu items with prices loaded from a configuration file
- **Order Processing**: Easy-to-use GUI for selecting menu items and quantities
- **Bill Generation**: Automatic calculation and generation of itemized bills with totals
- **Persistent Storage**: Save and retrieve customer and bill data
- **Currency Support**: Displays prices in Indian Rupees (₹)

## Project Structure

```
.
├── RestaurantManagementApp.java   # Main application with core business logic
├── RestaurantBillUI.java          # GUI implementation for order and billing
├── menu.txt                        # Menu items and prices configuration
└── README.md                       # This file
```

## File Descriptions

### RestaurantManagementApp.java
Contains the core business logic including:
- **Customer Class**: Manages customer information (name, contact, bill amount)
- **MenuItem Class**: Represents menu items with names and prices
- **Main Application Logic**: Handles order processing and bill calculations

### RestaurantBillUI.java
Implements the graphical user interface featuring:
- **MenuItem Class**: Menu item representation for the UI
- **Bill Class**: Represents a bill with bill number, date, order details, and total amount
- **GUI Components**: Swing-based interface for user interactions

### menu.txt
Configuration file containing the restaurant menu with items and prices:
- Idli - ₹60
- Dosa - ₹80
- Vada - ₹30
- Upma - ₹45
- Payasam - ₹70
- Pongal - ₹80
- Filter Coffee - ₹35
- Tea - ₹30
- Buttermilk - ₹20
- Coconut Water - ₹25

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- A text editor or IDE (Eclipse, IntelliJ IDEA, VS Code with Java extensions, etc.)

### Compilation

Compile all Java files:
```bash
javac RestaurantManagementApp.java RestaurantBillUI.java
```

### Running the Application

Run the main application:
```bash
java RestaurantManagementApp
```

Or run the billing UI:
```bash
java RestaurantBillUI
```

## Usage

1. **Launch the Application**: Start either the RestaurantManagementApp or RestaurantBillUI
2. **Select Menu Items**: Choose desired items from the menu and specify quantities
3. **Review Order**: Check the selected items and their prices
4. **Generate Bill**: Click the bill generation button to create an itemized bill
5. **View Bill**: The bill displays with bill number, date, order details, and total payable amount

## Technical Details

### Technologies Used
- **Java Swing**: For GUI components
- **Java AWT**: For layout and event handling
- **File I/O**: For reading menu configuration from `menu.txt`
- **Collections Framework**: For managing menu items, orders, and customer data

### Key Classes
- `Customer`: Encapsulates customer information
- `MenuItem`: Represents individual menu items
- `Bill`: Represents a complete bill with order details
- `RestaurantManagementApp`: Main application entry point
- `RestaurantBillUI`: UI implementation

## Future Enhancements

Potential improvements for future versions:
- Database integration for persistent data storage
- Advanced reporting and analytics
- Discount and promotional code support
- Multiple payment methods
- Kitchen display system (KDS) integration
- Customer loyalty program
- Tax calculations (CGST, SGST)
- Digital receipt generation and email support

## Notes

- Ensure `menu.txt` is in the same directory as the compiled Java classes
- Menu items are comma-separated (Item Name,Price) in the menu.txt file
- All prices are displayed in Indian Rupees (₹)

## License

This project is part of the java-restaurant-billing-system repository.

## Author

Created by JANANI0605

