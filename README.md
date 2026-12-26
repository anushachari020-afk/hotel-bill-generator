
# 🍽️ Shenoy Hotel – Billing Management System

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/IDE-Eclipse-purple?style=for-the-badge&logo=eclipseide" />
  <img src="https://img.shields.io/badge/Project-Academic-blue?style=for-the-badge" />
</p>

<p align="center">
  A simple and efficient Java application for customer billing, receipt generation and daily earnings management.
</p>

---

## 👩‍💻 Developed By

**Anusha P**

*Java Developer | Student Project*

---

## 📌 Project Overview

The Shenoy Hotel Billing System is a console-based application designed to simplify customer billing and daily sales management.

It allows employees to generate customer bills, calculate totals automatically, maintain receipt history, and view daily earnings reports.

## ✨ Features

- **Customer Billing:** Generate bills by selecting menu items and quantities.
- **Automatic Calculation:** Calculate item totals and grand totals.
- **Daily Bill Numbering:** Automatically assign bill numbers that reset each day.
- **Receipt Storage:** Save customer receipts in `Hotel.txt`.
- **Sales Tracking:** Maintain transaction records in `Sales.txt`.
- **Employee Authentication:** Password-protected daily earnings section.
- **Daily Earnings Report:** View total orders and earnings for a selected date.
- **Report Storage:** Save daily reports in a separate folder.

## 🛠️ Technologies Used

- Java
- Java Collections Framework (`LinkedHashMap`)
- File Handling
- Exception Handling
- Date and Time API
- Eclipse IDE

## 🍴 Menu Items

| Item | Price (₹) |
|---|---:|
| Masala Dosa | 35 |
| Neer Dosa | 30 |
| Puri Sagu | 40 |
| Idli Sambar | 30 |
| Pulav | 40 |
| Upittu | 25 |
| Bhonda Soup | 25 |
| Bajji | 20 |
| Kesari Bath | 25 |
| Set Dosa | 35 |
| Coffee | 10 |
| Tea | 10 |


## ▶️ How to Run

1. Install Java JDK.
2. Open Eclipse IDE.
3. Import or create a Java project.
4. Add `Hotel_bill.java` to the source folder.
5. Run the `Hotel_bill` class.
6. Follow the console menu instructions.

## 🔐 Employee Access

The daily earnings report requires an employee password.

**Demo password:** `1234567890`

*Note: This password is hardcoded for academic demonstration purposes and is not suitable for production security.*

## 📂 Project Structure

```text
hotel-bill-generator/
│
├── Hotel_bill.java
├── README.md
├── Hotel.txt
├── Sales.txt
│
└── DailyReports/
    └── Daily_Report_yyyy-MM-dd.txt
```

The text files and report folder are generated when the application runs.

## 🎯 Project Objective

To develop a simple and efficient billing system that reduces manual calculation errors and helps maintain organized daily sales records.

## 👩‍💻 Developed By

Academic Java Project – Shenoy Hotel Billing System
:::
