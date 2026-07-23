# Student Budget Tracker

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)
![OOP](https://img.shields.io/badge/OOP-Java-blue?style=for-the-badge)
![File I/O](https://img.shields.io/badge/File%20Persistence-Implemented-success?style=for-the-badge)

A Java-based console application designed to help students manage personal finances by tracking income, expenses, and monthly budgets. The system applies Object-Oriented Programming (OOP), Java Collections, and File I/O to simulate a simple real-world budgeting tool.

---

## Project Overview

The Student Budget Tracker allows users to record financial transactions, categorize spending, and generate monthly financial reports. It is built with a modular architecture that separates data models, business logic, reporting, and file handling.

This project demonstrates core software engineering principles such as:
- Encapsulation
- Separation of concerns
- Data persistence
- Modular design
- Basic financial analytics

---

## Features

### Transaction Management
- Add income transactions (positive values)
- Add expense transactions (negative values)
- Store transaction details including:
  - Date
  - Category
  - Amount
  - Description

---

### Categories
Predefined spending categories using enums:
- FOOD
- TRANSPORT
- DATA
- RENT
- OTHER

---

### Budget Tracking
- Set monthly budget limits
- Track total spending
- View remaining budget
- Detect overspending conditions

---

### Reporting System
- Monthly income vs expenses summary
- Category-wise spending breakdown
- Financial health analysis based on spending ratio
- Balance calculation

---

### File Persistence
- Save all transactions to a local file (`transactions.txt`)
- Load previous session data automatically on startup
- Ensures data is retained between sessions

---

### Search & Filter
- Filter transactions by category
- View complete transaction history
- Sort and analyse spending patterns

---

## Technologies Used

- Java (Core)
- Object-Oriented Programming (OOP)
- Java Collections Framework (`ArrayList`, `HashMap`)
- File I/O (BufferedReader / BufferedWriter)
- LocalDate API

---

## Project Architecture

The system follows a layered structure:
BudgetApp.java → Application entry point & menu system
BudgetManager.java → Core business logic (transactions & calculations)
ReportGenerator.java → Financial reporting & analytics
Transaction.java → Data model for financial records
Category.java → Enum for transaction types
Budget.java → Budget limit & tracking logic
FileHandler.java → Data persistence (save/load operations)


---

## Application Flow

1. Application starts (`BudgetApp`)
2. Existing data is loaded from file (`FileHandler`)
3. User interacts via console menu:
   - Add income/expense
   - View transactions
   - Search by category
   - View reports
4. Data is stored in memory (`BudgetManager`)
5. On exit, data is saved back to file

---

## Menu Options


===== SA STUDENT BUDGET TRACKER =====

Add Income
Add Expense
View Transactions
Search by Category
View Monthly Summary
Exit

---

##  Financial Logic

### Income
- Positive values
- Added directly to total income

### Expenses
- Stored as negative values
- Converted using `Math.abs()` for calculations

### Budget Warnings
- 80% usage → Warning state
- 100%+ usage → Overspending alert

### Financial Health Score
Calculated using:

expense-to-income ratio = total expenses / total income


Interpretation:
- < 0.5 → Excellent financial control
- 0.5 – 0.8 → Moderate spending
- 0.8 – 1.0 → High spending risk
- > 1.0 → Overspending

---

## Key Learning Outcomes

This project demonstrates:

- Strong understanding of OOP design
- Separation of business logic and UI
- Working with Java Collections
- File handling for persistence
- Real-world problem solving (budgeting system design)
- Basic data analytics implementation

---

## File Storage Format

Transactions are stored in CSV format:


date,category,amount,description
2026-07-03,FOOD,-50.0,lunch
2026-07-03,DATA,-100.0,airtime


---

## Future Improvements

Planned enhancements include:
- GUI version using JavaFX
- Database integration (MySQL or SQLite)
- User authentication system
- Monthly budget alerts via notifications
- Data visualization (charts and graphs)
- Export reports to PDF

---

## Author

Developed by: **Ashley Thabang Phahlamohlaka**  
Focus: Java Development | Software Engineering Fundamentals

---

## Project Status

Functional CLI application  
File persistence implemented  
Reporting system complete  
Actively improving and expanding features
