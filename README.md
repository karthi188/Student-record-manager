# Student Record Manager (Java)

A console-based application to manage student records, built with core Java.

## Features
- Add, view, search, update and delete student records
- Data is saved to `students.csv`, so records stay after the program closes
- Input validation for IDs, names and CGPA
- Object-oriented design with separate classes for the model, the logic and the menu

## Concepts used
Classes and objects, encapsulation, ArrayList (Collections), File I/O (BufferedReader, PrintWriter), exception handling, try-with-resources, loops and switch.

## Project structure
- `Student.java`: Student model (fields, getters/setters, CSV conversion)
- `StudentManager.java`: CRUD operations and file handling
- `Main.java`: Menu-driven user interface

## How to run
    javac *.java
    java Main

Requires JDK 8 or higher.
