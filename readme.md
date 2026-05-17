# Student Management System

A modular, console-based CRUD (Create, Read, Update, Delete) application built using Java. The project showcases clean separation of concerns by isolating data layers, command menus, and utility operations into independent, manageable modules.

## Project Structure
```text
StudentManagementSystem/
├── src/
│   ├── Student.java         # Data model representing a student entity
│   ├── Database.java        # Volatile in-memory ArrayList cache layer
│   ├── InputHelper.java     # Centralized Scanner helper for user input streams
│   ├── Menu.java            # Terminal interface navigation display
│   ├── StudentManager.java  # Handles record creation and roster printing
│   ├── SearchUtility.java   # Logic module for querying records by ID
│   ├── DeleteUtility.java   # Logic module for removing records from memory
│   └── Main.java            # Execution engine and master runtime controller loop
└── README.md                # Project documentation
