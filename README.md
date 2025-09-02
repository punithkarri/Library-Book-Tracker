# Library Book Tracker - Java DSA Project

A comprehensive Java-based library management system that demonstrates Object-Oriented Programming principles and Data Structures & Algorithms concepts.

## 🏗️ Project Structure

### Classes Overview

1. **Book.java** - Represents a book entity with proper encapsulation
2. **Library.java** - Manages book collection using HashMap and LinkedList
3. **Executor.java** - Driver class with menu-driven console interface

## 🔧 Data Structures Used

### HashMap<Integer, Book>
- **Purpose**: Fast O(1) lookups by book ID
- **Operations**: 
  - Search by ID: O(1) average case
  - Add book: O(1) average case
  - Remove by ID: O(1) average case

### LinkedList<Book>
- **Purpose**: Maintains insertion order for display
- **Operations**:
  - Add book: O(1) - insertion at end
  - Remove book: O(n) - linear search required
  - Display all: O(n) - sequential traversal
  - Search by title: O(n) - linear search

## ⚡ Time Complexity Analysis

| Operation | HashMap | LinkedList | Overall |
|-----------|---------|------------|---------|
| Search by ID | O(1) | - | O(1) |
| Search by Title | - | O(n) | O(n) |
| Add Book | O(1) | O(1) | O(1) |
| Remove by ID | O(1) | O(n) | O(n) |
| Display All | - | O(n) | O(n) |

## 🚀 Features

### Core Functionality
- ✅ Add new books with validation
- ✅ Remove books by ID
- ✅ Search books by ID (fast HashMap lookup)
- ✅ Search books by title (linear search)
- ✅ Display all books in insertion order
- ✅ Update book availability status

### DSA Demonstrations
- ✅ HashMap for O(1) ID-based operations
- ✅ LinkedList for ordered traversal
- ✅ Time complexity analysis in comments
- ✅ Performance measurement in search operations
- ✅ Space-time trade-off demonstration

### OOP Principles
- ✅ Encapsulation with private fields
- ✅ Proper getter/setter methods
- ✅ Constructor with validation
- ✅ Method overriding (toString, equals, hashCode)
- ✅ Exception handling for invalid inputs

## 🎯 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal

### Compilation
```bash
javac *.java
```

### Execution
```bash
java Executor
```

### Sample Menu Options
1. Add a new book
2. Remove a book
3. Search book by ID (O(1) - HashMap)
4. Search book by title (O(n) - LinkedList)
5. Display all books (O(n) - LinkedList)
6. Show DSA analysis
7. Exit

## 📊 Sample Data

The system initializes with sample books:
- The Great Gatsby - F. Scott Fitzgerald
- To Kill a Mockingbird - Harper Lee
- 1984 - George Orwell
- Pride and Prejudice - Jane Austen
- The Hobbit - J.R.R. Tolkien

## 🔍 Key DSA Concepts Demonstrated

### 1. Hash Table Operations
- Fast key-value lookups using HashMap
- Collision handling (automatic in Java HashMap)
- Hash function implementation (Integer.hashCode())

### 2. Linked List Traversal
- Sequential access pattern
- Insertion order maintenance
- Linear search implementation

### 3. Space-Time Trade-offs
- Extra space (storing books in both structures) for better time complexity
- HashMap: Fast lookups but no order guarantee
- LinkedList: Ordered but slower searches

### 4. Algorithm Analysis
- Big O notation in comments
- Performance measurement in search operations
- Comparison of different data structure approaches

## 🛡️ Exception Handling

- Input validation for empty strings
- Duplicate ID prevention
- Number format validation
- Null pointer protection
- Graceful error messages

## 📝 Code Quality Features

- Comprehensive inline comments
- JavaDoc-style documentation
- Consistent naming conventions (camelCase)
- Proper access modifiers
- Modular design with single responsibility

## 🎓 Learning Outcomes

This project demonstrates:
1. **Data Structure Selection**: Choosing appropriate DS for specific operations
2. **Time Complexity Analysis**: Understanding Big O notation in practice
3. **OOP Design**: Encapsulation, inheritance concepts, and clean code
4. **Exception Handling**: Robust error management
5. **Performance Optimization**: Trade-offs between space and time

## 🔧 Future Enhancements

Potential improvements:
- Binary Search Tree for sorted operations
- Database integration for persistence
- GUI implementation
- Advanced search algorithms
- Book borrowing/returning system
- User authentication

---

**Note**: This project is designed for educational purposes to demonstrate DSA concepts and OOP principles in Java.

