# 🎓 Student Record Management System

A console-based Java application that demonstrates the practical implementation of **Binary Search Tree (BST)**, **Linked List**, and **Stack** to efficiently manage student records.

---

## 📌 Overview

The **Student Record Management System** is a menu-driven Java application developed for educational purposes to demonstrate the practical use of Data Structures and Algorithms (DSA).

The application stores student records using a **Binary Search Tree (BST)**, where each student is uniquely identified by their Student ID. Each student maintains a **Linked List** of enrolled courses, while a **Stack** is used to implement the Undo Delete feature.

---

## ✨ Features

* ➕ Add New Student
* 📚 Add Course to Student
* 🔍 Display Student Record
* 🗑️ Delete Student
* ↩️ Undo Last Deletion
* ❌ Exit Application

---

## 🛠 Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Binary Search Tree (BST)
* Linked List
* Stack
* Command Line Interface (CLI)

---

## 📂 Project Structure

```text
Student-Record-Management-System
│
├── main.java
├── StudentNode.java
├── CourseNode.java
├── StackNode.java
└── README.md
```

---

## 📊 Data Structures Used

| Data Structure           | Purpose                                  |
| ------------------------ | ---------------------------------------- |
| Binary Search Tree (BST) | Stores student records by Student ID     |
| Linked List              | Stores enrolled courses for each student |
| Stack                    | Supports Undo Delete functionality       |

---

## ⚙️ Prerequisites

* Java Development Kit (JDK 8 or later)
* Command Prompt (CMD) or Terminal
* Git (optional)

---

## 🚀 Installation

### Clone the Repository

```bash
git clone https://github.com/yasirurashmika317-hub/Student-Record-Management-System.git
```

### Navigate to the Project Folder

```bash
cd Student-Record-Management-System
```

### Compile the Program

```bash
javac main.java
```

### Run the Application

```bash
java StudentRecordSystem
```

---

## 💻 Application Menu

```text
========== Student Record Management System ==========

1. Add New Student
2. Add Course to Student
3. Display Student Record
4. Delete Student
5. Undo Last Deletion
6. Exit

======================================================
```

---

## 📸 Sample Output

```text
Enter Student ID : 101
Enter Student Name : Alice Perera

Student added successfully.

Enter Course Code : ICT143
Enter Marks : 85.5

Course added successfully.

Student ID : 101
Student Name : Alice Perera

Courses
--------------------------
ICT143     Marks : 85.5
```

---

## 🚧 Current Limitations

* Data is stored only during program execution.
* Records are lost after closing the application.
* Duplicate course codes are not validated.
* Console-based interface only.

---

## 🚀 Future Improvements

* File or Database Storage
* Student Update Function
* Course Removal
* GPA Calculation
* Student Search Filters
* JavaFX/Swing GUI Version

---

## 👨‍💻 Author

**Yasiru Rashmika**

GitHub: https://github.com/yasirurashmika317-hub

---

## 📄 License

This project was developed for educational and academic purposes.
