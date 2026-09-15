# Course Registration System

A Java-based command-line project designed to model a simple student course registration workflow. This project was built as a practical exercise in object-oriented programming, data management, and problem-solving using real-world academic registration logic.

## Project overview

This application allows a student to:
- view available courses
- search for a course by ID
- check previously completed courses
- register for a course if prerequisites are met
- remove a course from their schedule
- view their academic profile
- save updates back to data files for future use

The program is intended to simulate a simplified university registration system and demonstrates how business rules, file input/output, and user interaction can be combined into one Java application.

## What I built

This project focuses on core software engineering fundamentals that are especially relevant for a second-year student building a portfolio:

- Java application structure and class-based design
- object interaction between Student and Course objects
- validation for user input and invalid choices
- prerequisite checking for course eligibility
- enrollment tracking and capacity management
- text file persistence for storing student and course records

## Main features

- Browse the full course catalog
- Search by course code such as CS330 or CS401
- View previously completed courses for the student
- Register for classes while enforcing prerequisite logic
- Prevent duplicate or repeated registrations
- Remove a course from the current semester schedule
- Display the student profile, including completed and upcoming classes
- Save progress to text files so the program retains updated data

## File structure

- MainClient.java — main menu and application flow
- Student.java — student profile and registration rules
- Course.java — course object and enrollment logic
- CS-26F.txt — catalog of available courses
- A20123456.txt — sample student record
- README.md — project overview and portfolio summary

## Technologies used

- Java
- Object-Oriented Programming (OOP)
- File I/O using Java standard libraries
- Console-based input and validation
- Data parsing and logic handling for academic records

## How to run

1. Open a terminal in the project folder.
2. Compile the project:
   ```bash
   javac *.java
   ```
3. Run the application:
   ```bash
   java MainClient
   ```
4. Enter the student file name when prompted, such as:
   ```bash
   A20123456
   ```

## Skills this project demonstrates

### Java programming fundamentals
- Classes, objects, and methods
- Encapsulation and data modeling
- Basic algorithm design and control flow

### Problem solving and software logic
- Implementing business rules for registrations
- Checking prerequisites and class constraints
- Managing state across a simple application workflow

### File handling and persistence
- Reading data from text files
- Writing updates back to storage
- Working with structured records and parsing input

### User experience and validation
- Interactive menu design
- Handling invalid input gracefully
- Designing simple checks for safe and logical actions

## Why this is a good portfolio project

This project shows that I can take an idea, model it in Java, implement core functionality, and create a usable program from scratch. It is a strong example of beginner-to-intermediate software development work and highlights practical skills that are useful in internships, coursework, and early professional work.

As a second-year student, this project demonstrates:
- foundational programming ability
- logical thinking and debugging
- strong interest in software development
- willingness to build projects that solve real-world problems

## Future improvements

Possible next steps for this project include:
- adding a graphical user interface
- improving validation and error handling
- supporting multiple students and course sections
- using a database instead of text files
- adding sorting, filtering, and reporting features