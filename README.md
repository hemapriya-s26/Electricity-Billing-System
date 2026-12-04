# ⚡ Electricity Billing System

A Java-based Electricity Billing System developed using **Java Swing**. This project provides a simple graphical user interface to manage customer details, generate electricity bills, calculate charges based on units consumed, and view generated bills.

---

## 👩‍💻 Internship Details

| Detail | Information |
|---|---|
| Intern Name | HEMAPRIYA S |
| Intern ID | CIS719 |
| Internship Duration | 4 Weeks |
| Project Name | Electricity Billing System |

---

## 📌 Project Overview

The Electricity Billing System is a desktop application developed using Java Swing.

The application helps manage electricity customer information and calculate electricity bills based on the number of units consumed.

It uses Java ArrayList to store customer and bill information temporarily during application execution.

---

## 🛠️ Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **IDE:** Visual Studio Code
- **Data Storage:** ArrayList (In-memory storage)
- **Version Control:** GitHub

---

## ✨ Features

1. **Home Page**
   - Provides navigation to all major application features.

2. **Add Customer**
   - Add new customer details.
   - Store Customer ID, Name, Address, Meter Number, and Phone Number.

3. **Generate Bill**
   - Search customers using Customer ID.
   - Retrieve customer details automatically.
   - Enter electricity units consumed.
   - Calculate the electricity bill automatically.

4. **View Bill**
   - Search generated bills using Customer ID.
   - Display customer details, units consumed, and total bill amount.

5. **Logout**
   - Exit the application.

---

## 💰 Electricity Tariff Structure

The application calculates electricity charges using the following tariff:

| Units Consumed | Rate |
|---|---|
| 0–100 Units | ₹2 per unit |
| 101–200 Units | ₹3 per unit |
| Above 200 Units | ₹5 per unit |

### Example Calculation

For 150 units consumed:

- First 100 units × ₹2 = ₹200
- Next 50 units × ₹3 = ₹150

**Total Electricity Bill = ₹350**

---

## 📸 Project Screenshots

The following screenshots demonstrate the application's interface and functionality.

### 1. Home Page
Displays the main menu with the available options.

### 2. Add Customer
Allows users to enter and save customer information.

### 3. Customer Added Successfully
Displays a confirmation message after saving customer details.

### 4. Generate Bill
Allows users to search for a customer and enter electricity units consumed.

### 5. Bill Calculation
Displays the calculated electricity bill amount.

### 6. View Bill
Displays previously generated bill details using Customer ID.

---

## 📂 Project Structure

```text
Electricity-Billing-System/
│
├── src/
│   ├── Main.java
│   ├── HomeFrame.java
│   ├── AddCustomerFrame.java
│   ├── GenerateBillFrame.java
│   ├── ViewBillFrame.java
│   ├── Customer.java
│   └── Bill.java
│
└── Screenshots/
    ├── HomePage.png
    ├── AddCustomer.png
    ├── CustomerAdded.png
    ├── GenerateBill.png
    ├── BillCalculation.png
    └── ViewBill.png
```

---

## ▶️ How to Run the Project

1. Clone or download this repository.
2. Open the project in Visual Studio Code.
3. Make sure Java JDK is installed.
4. Open the `src` folder.
5. Run `Main.java`.
6. The Electricity Billing System Home Page will appear.
7. Select the required option to use the application.

---

## 💾 Data Storage

This project uses Java ArrayList for storing customer and bill information.

**Note:** The application currently uses temporary in-memory storage. Customer and bill information will be lost when the application is closed.

---

## 🎯 Project Objective

The main objective of this project is to develop a simple electricity billing application using Java Swing while understanding object-oriented programming concepts, event handling, GUI development, and collection frameworks in Java.

---

## 👩‍💻 Author

Developed as part of an internship project.

**Project Name:** Electricity Billing System

**Technology:** Java Swing

---

⭐ Thank you for visiting my project repository!
