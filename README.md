# 🎓 Student Management System  
A simple and clean **Java Console Application** that performs complete **CRUD operations** using **MySQL** and **JDBC**.

This project demonstrates core Java programming, database connectivity, object-oriented design, and clean code structuring (DAO pattern).  
Perfect for beginners and excellent to showcase on your resume.

---

## 🚀 Features

✔ Add Student  
✔ View All Students  
✔ Search Student by Roll Number  
✔ Update Student Details  
✔ Delete Student  
✔ JDBC + MySQL Database Connectivity  
✔ Modular Code (DAO + Model + Utility Classes)  

---

## 🧱 Project Structure
    Student_Management_System/
    │
    ├── src/
    │ ├── Main.java
    │ ├── model/
    │ │ └── Student.java
    │ ├── dao/
    │ │ └── StudentDAO.java
    │ ├── util/
    │ └── DBConnection.java
    │
    ├── lib/
    │ └── mysql-connector-j-9.5.0.jar

---

## 🗄 Database Setup (MySQL)

    CREATE DATABASE student_db;
    
    USE student_db;
    
    CREATE TABLE students (
        roll_no INT PRIMARY KEY,
        name VARCHAR(50),
        course VARCHAR(50),
        marks INT
    );

---

## ▶ How to Run

Open the project folder in VS Code

Ensure MySQL is running

Update database username & password in:
      
    src/util/DBConnection.java
Run the file:

    Main.java
Once connected successfully, you’ll see:

    ✔ Connected to MySQL database successfully.

---

## 📸 Sample Output
    ====== Student Management System ======
    1. Add Student
    2. View All Students
    3. Search Student by Roll No
    4. Update Student
    5. Delete Student
    6. Exit
    Enter your choice:

---

## 🛠 Technologies Used
Java (JDK 17+)

MySQL

JDBC

DAO Design Pattern

VS Code (Java Extension Pack)

---

## 📌 Future Enhancements (If You Want to Add Later)

Store email, phone number, gender, address

Export students to CSV

Add validation (marks must be 0–100, etc.)
