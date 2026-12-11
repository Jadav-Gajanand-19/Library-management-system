# 📚 Library Management System

A console-based **Library Management System developed using Java**, designed to simplify and automate basic library operations such as book management, member registration, borrowing, returning, and fine calculation.

The project demonstrates core Java programming concepts, Object-Oriented Programming (OOP), Java Collections Framework, and date handling through a practical real-world application.

## 🚀 Features

### 1. Book Management
- Add new books with unique Book IDs.
- Store book details including title, author, and category.
- Display all books with their availability status.
- Search books by title or author.

### 2. Member Management
- Register new library members.
- Automatically generate unique Member IDs.
- Maintain member information, including name and email.
- Display registered members.

### 3. Borrowing and Returning
- Issue books to registered members.
- Maintain individual borrowing records.
- Automatically generate loan IDs.
- Track issue dates and due dates.
- Update book availability after borrowing and returning.
- Restrict members to a maximum of three active borrowed books.

### 4. Fine Management
- Automatically calculate overdue fines.
- Provide a 14-day borrowing period.
- Charge ₹5 per overdue day.
- Display the fine amount when a book is returned.

### 5. Loan Tracking
- Maintain active and completed loan records.
- Display currently borrowed books.
- Track borrowing and return status.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Collections Framework | Managing books, members, and loans |
| HashMap | Efficient record storage and retrieval |
| ArrayList / Collections | Collection-based data handling |
| LocalDate API | Issue dates and due-date calculations |
| Exception Handling | Input validation and error handling |

## 🏗️ Project Architecture

The application follows an object-oriented structure with four primary classes.

```text
LibraryManagementSystem/
│
├── LibraryApp.java
│   └── Main application and menu management
│
├── Book
│   └── Book information and availability
│
├── Member
│   └── Member information
│
└── Loan
    └── Borrowing and returning transactions
```

### Class Responsibilities

- **Book:** Maintains book details and availability status.
- **Member:** Stores registered member information.
- **Loan:** Tracks borrowing transactions, issue dates, due dates, and return dates.
- **LibraryApp:** Coordinates library operations and provides the interactive console menu.

## ⚙️ Installation and Execution

### Prerequisites
- Java Development Kit (JDK 8 or above).
- Any Java IDE (IntelliJ IDEA, Eclipse, or VS Code) or a command-line terminal.

### Step 1: Clone the Repository

```bash
git clone <your-repository-url>
```

### Step 2: Navigate to the Project Directory

```bash
cd LibraryManagementSystem
```

### Step 3: Compile the Program

```bash
javac LibraryApp.java
```

### Step 4: Execute the Application

```bash
java LibraryApp
```

## 🖥️ Application Menu

```text
========== LIBRARY MANAGEMENT SYSTEM ==========

1. Add Book
2. Display All Books
3. Register Member
4. Display Members
5. Borrow Book
6. Return Book
7. Search Book
8. Display Active Loans
9. Exit

Enter your choice:
```

## 💡 Core Java Concepts Demonstrated

- **Encapsulation:** Using private data members and public getter/setter methods.
- **Classes and Objects:** Modeling books, members, and loan transactions.
- **Constructors:** Initializing objects with appropriate values.
- **Collections Framework:** Managing dynamic records using HashMap.
- **Control Structures:** Implementing menu-driven operations using loops and switch-case.
- **Exception Handling:** Handling invalid user input.
- **Java Date and Time API:** Managing borrowing periods and calculating overdue durations.
- **Object-Oriented Design:** Separating responsibilities across multiple classes.

## 🔮 Future Enhancements

The project can be extended with the following features:

- MySQL database integration using JDBC for persistent data storage.
- Admin and member authentication.
- Role-based access control.
- Book reservation and waiting-list management.
- Graphical User Interface using Java Swing or JavaFX.
- Advanced reporting and library analytics.
- Fine payment and transaction history.
- Multithreading and improved transaction management.

## 🎯 Project Objective

The primary objective of this project is to develop a practical understanding of Java programming and Object-Oriented Design by implementing a real-world library management scenario.

It serves as a foundation for exploring advanced Java technologies, database connectivity, and enterprise application development.

---

**Developed with Java ☕ | Learning by Building 🚀**
