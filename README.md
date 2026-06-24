# Stock Trading Platform

## Project Overview

The Stock Trading Platform is a Java-based console application that simulates a basic stock market environment. Users can view available stocks, buy and sell shares, track portfolio performance, and save portfolio data using file handling.

This project demonstrates Object-Oriented Programming (OOP), Collections Framework, and File Handling concepts in Java.

## Features

* Display available stocks and their prices
* Buy stocks based on available balance
* Sell owned stocks
* Track portfolio holdings
* View remaining account balance
* Save portfolio details to a text file
* Menu-driven console interface

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* ArrayList
* HashMap
* File Handling
* VS Code

## Project Structure

CodeAlpha_StockTradingPlatform

├── Stock.java

├── User.java

├── TradingPlatform.java

├── portfolio.txt

└── README.md

## Classes Used

### Stock.java

Stores stock details such as:

* Stock Name
* Stock Price

### User.java

Manages:

* User Balance
* Portfolio Holdings
* Buy Operations
* Sell Operations

### TradingPlatform.java

Provides:

* Market Data Display
* Buy/Sell Menu
* Portfolio Tracking
* File Saving

## How to Run

### Step 1: Compile

```bash
javac Stock.java User.java TradingPlatform.java
```

### Step 2: Run

```bash
java TradingPlatform
```

## Sample Output

===== STOCK TRADING PLATFORM =====

1. View Market

2. Buy Stock

3. Sell Stock

4. View Portfolio

5. Save Portfolio

6. Exit

Enter Choice: 1

Market Data

TCS : ₹3500.0

INFOSYS : ₹1500.0

WIPRO : ₹450.0

RELIANCE : ₹2800.0

## Portfolio File

The application saves portfolio details inside:

portfolio.txt

Example:

User: Kartik

Balance: ₹90500.0

TCS : 5

INFOSYS : 8

## Learning Outcomes

* Java Fundamentals
* Object-Oriented Programming
* Collections Framework
* File Handling
* Console-Based Application Development

## Future Enhancements

* Real-Time Stock Prices
* Database Integration
* User Authentication
* GUI Interface
* Portfolio Analytics

## Author

Arman Sahu

CodeAlpha Java Programming Internship Project
