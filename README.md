# 📚 Student Management System (Java + iText PDF)

## 📖 Overview
The **Student Management System** is a Java-based desktop application for managing student records efficiently.  
It provides features for adding, editing, and deleting student data, generating PDF reports, and organizing information in a user-friendly interface.  

This project is implemented using **Java Swing** for the GUI and **iText 5** for PDF generation.

---

## 🚀 Features
- **📋 Add, Edit, Delete Students** – Manage student information with ease.
- **🖼 Logo Support in PDFs** – Add a school/college logo to generated PDF reports.
- **📄 Generate PDF Reports** – Export student lists to well-formatted PDF files.
- **🔍 Search & Filter** – Quickly find students from the list.
- **🖥 GUI-based Application** – No need for command-line operations.
- **🗂 Separate Interfaces** – Dedicated screens for:
  - Managing Students
  - Adding Documents
  - Editing Student Information
- **💡 Responsive Layout** – Improved navbar design for better space utilization.

---

## 🛠 Technologies Used
- **Java (Swing)** – GUI components
- **iText PDF (v5.5.13.3)** – PDF generation
- **Java AWT** – Image handling
- **Java Collections** – Data storage

---

## 📂 Project Structure

StudentManagementSystem/
│
├── libs/
│ └── itextpdf-5.5.13.3.jar # PDF library
│
├── StudentManagementSystem.java # Main source file
├── README.md # Project documentation
└── school_logo.png # Logo image for PDF reports


---

## ⚙️ Installation & Setup

### 1️⃣ Clone or Download the Repository
```bash
git clone https://github.com/your-username/student-management-system.git
cd student-management-system
```


## 2️⃣ Add iText Library

Download iTextPDF v5.5.13.3 from

https://mvnrepository.com/artifact/com.itextpdf/itextpdf/5.5.13.3


Place the .jar file in the libs/ directory.

### 3️⃣ Compile the Project
```bash
javac -cp ".;libs/itextpdf-5.5.13.3.jar" StudentManagementSystem.java
```
(On Mac/Linux use : instead of ;)

### 4️⃣ Run the Project
```bash
java -cp ".;libs/itextpdf-5.5.13.3.jar" StudentManagementSystem
```

### 🖼 Adding a Logo
Place your logo file (e.g., school_logo.png) in the project folder.
Ensure the file name matches what’s set in the Java code.
The logo will be scaled and placed in the top-left corner of PDF reports.

### 📑 PDF Report Example
When you generate a PDF, it will include:
School/College Logo
Title: "Student Report"
Table of students with columns:
Roll Number
Name
Class
Section

### 🧠 Future Improvements

🔹 Database support (MySQL/PostgreSQL)
🔹 Student photo upload feature
🔹 Export in Excel format
🔹 Advanced filtering & sorting
🔹 User authentication (login system)
🔹 Cloud-based storage for student data


### 👨‍💻 Author

```bash
Gaurang Gautam
Aspiring Full Stack Developer | Java & MERN Stack Enthusiast
```

### 📜 License
This project is licensed under the MIT License – feel free to modify and use it for educational purposes.