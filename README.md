<div align="center">

# 📚 Library Book Tracker

### *Object-Oriented Console Library Management System in Java*

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![CI](https://img.shields.io/github/actions/workflow/status/punithkarri/Library-Book-Tracker/ci.yml?style=for-the-badge&label=CI)](https://github.com/punithkarri/Library-Book-Tracker/actions)
[![License: MIT](https://img.shields.io/github/license/punithkarri/Library-Book-Tracker?style=for-the-badge)](LICENSE)

> A modular Java OOP application demonstrating inheritance, abstraction, encapsulation, and collection-based catalog operations with automated assertions in GitHub Actions.

</div>

---

## 📌 Overview

**Library Book Tracker** models core library circulation and inventory workflows using clean Java object-oriented design. It separates data modeling (`Book`), catalog state and search/borrow/return logic (`Library`), and interactive console execution (`Executor`), backed by deterministic unit assertions (`LibraryTest`).

---

## ✨ Key Features

- **Catalog Management (`Library`)** — Add, remove, list, and search books across the collection.
- **Circulation Tracking** — Borrow and return workflows with availability state transitions and validation against invalid or duplicate operations.
- **Domain Modeling (`Book`)** — Encapsulated metadata (ID, title, author, availability status) and formatted display helpers.
- **Interactive CLI (`Executor`)** — Menu-driven console interface for managing records interactively.
- **Automated Verification (`LibraryTest`)** — Standalone Java assertion suite (`java -ea LibraryTest`) verifying catalog creation, search, borrowing, returning, and edge cases in CI.

---

## 🏗️ Architecture

```mermaid
flowchart LR
    User["Console User"] --> Executor["Executor (CLI Menu)"]
    Executor --> Library["Library (Catalog & Circulation Logic)"]
    Library --> Book["Book (Domain Entity)"]
    Test["LibraryTest (7 Assertions)"] --> Library
```

---

## 📁 Project Structure

```text
Library-Book-Tracker/
├── .github/workflows/ci.yml   # Automated javac build & assertion CI workflow
├── .gitignore                 # Excludes compiled *.class artifacts
├── Book.java                  # Book entity model & state accessors
├── Library.java               # Collection management, borrow/return, and search logic
├── Executor.java              # Interactive console application entry point
├── LibraryTest.java           # Unit assertion test suite (7 assertions)
└── README.md
```

---

## ⚙️ Installation & Running Locally

### Prerequisites
- **Java Development Kit (JDK)** 17 or newer (`javac` & `java`)

### Compile & Run the CLI
```bash
javac Book.java Library.java Executor.java
java Executor
```

---

## 🧪 Testing & Verification

Run the assertion test suite locally (requires `-ea` to enable Java `assert` statements):

```bash
javac Book.java Library.java LibraryTest.java
java -ea LibraryTest
```

Expected output:
```text
ALL LIBRARY BOOK TRACKER TESTS PASSED (7 assertions)
```

---

## 👤 Author

**Karri Punith**
- GitHub: [@punithkarri](https://github.com/punithkarri)
- Portfolio: [karri-punith.vercel.app](https://karri-punith.vercel.app/)
- LinkedIn: [linkedin.com/in/karripunith](https://www.linkedin.com/in/karripunith/)
