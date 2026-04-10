# Expense Tracker with Analytics Engine

## Overview

A command-line based Java application designed to track daily expenses and generate analytical insights.
The system focuses not only on storing data but also on processing and analyzing it using Java Streams and collections.

---

## Features

### Core Functionality

* Add expense with:

  * Amount
  * Category
  * Timestamp (auto-generated)
* View all recorded expenses
* Persistent storage using file handling

---

### Analytics Engine

* Monthly expense summary
* Aggregation using Stream API

---

## Project Structure

```
EXPENSE-TRACKER/
│
├── model/
│   └── Expense.java
│
├── services/
│   ├── ExpenseManager.java
│   └── AnalyticsService.java
│
├── util/
│   └── FileHandler.java
│
├── MainApp.java
├── .gitignore
└── README.md
```

---

## Tech Stack

* Java (Core Java)
* Collections Framework (List, Map)
* Stream API
* File I/O (BufferedReader, BufferedWriter)
* Date-Time API (LocalDateTime)

---

## How It Works

1. User interacts through a CLI menu
2. Expenses are stored in memory using `List<Expense>`
3. Each new expense is appended to a file (`expenses.txt`)
4. On startup, data is loaded back into memory
5. Analytics are computed using stream operations

---

## Sample Data Format

```
amount,category,timestamp
240.0,Snacks,2026-04-10T09:59:04
780.0,Sports,2026-04-10T10:01:18
```

---

## How to Run

### Compile

```
javac MainApp.java
```

### Run

```
java MainApp
```

---

## Key Concepts Demonstrated

* Object-Oriented Design (Separation of concerns)
* File persistence handling
* Stream-based data processing
* Error handling and defensive parsing
* Modular architecture (model, service, util layers)

---

## Future Improvements

* Detect unusual spending patterns
* Add category ranking system
* Export analytics reports
* Add GUI (JavaFX / Swing)
* Database integration (MySQL / SQLite)

---

## Notes

* `.class` files are not required in the repository
* `expenses.txt` is excluded via `.gitignore` to avoid data duplication

---

## Author

Harsh Verdhan Singh

---
