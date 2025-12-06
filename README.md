📘 Java Programming – Assignment 03 (Unit 3)
School of Engineering & Technology (SOET)
Department: SOET
Session: 2025–2026
Programme: B.Tech Computer Science Engineering
Semester: III
Course Name: Java Programming
Faculty: Dr. Meenu
Assignment Number: 03
🧑‍🎓 Student Details
Field	Information
Name	Sabir
Roll No.	2501011308
Programme	B.Tech CS (Core)
Section	D
University	K.R. Mangalam University
Father’s Name	Ali Mohammad
Date of Birth	07/01/2003
📝 Project Title:
Student Result Management System Using Exception Handling
📌 Problem Statement

Design and implement a Student Result Management System in Java that:

Collects student details and marks for 3 subjects

Validates marks and handles errors using exception handling

Calculates the average marks and determines Pass/Fail

Demonstrates:

Built-in exceptions

Custom exceptions

throw, throws, try–catch, and finally

Input validation

Checked & unchecked exceptions

🎯 Project Objectives

Understand & apply Java exception handling

Classify checked vs. unchecked exceptions

Declare & throw exceptions using throw and throws

Create & use custom exception class (InvalidMarksException)

Write robust programs using try-catch-finally

Build real-world Java applications with error handling

📘 Learning Outcomes

By completing this assignment, students will be able to:

Identify & handle runtime errors

Apply Java’s exception architecture

Build modular, clean, and error-resistant applications

Use custom exceptions for business logic

Manage user inputs safely

🧱 Project Requirements & Class Design
✔ 1. Student Class
Attributes

rollNumber – Integer

studentName – String

marks – Integer array (3 subject marks)

Methods
Method	Description
validateMarks()	Checks each mark is between 0–100; throws InvalidMarksException
calculateAverage()	Returns average of 3 marks
displayResult()	Shows roll number, name, marks, average, Pass/Fail
✔ 2. Custom Exception
InvalidMarksException extends Exception

Created for handling invalid marks

Constructor accepts a custom message

Thrown when marks < 0 or > 100

✔ 3. User Interface Class – ResultManager
Attributes

Array of Student objects

Scanner object for input

Methods
Method	Description
addStudent()	Accepts data; calls validateMarks(); throws & catches exceptions
showStudentDetails()	Searches student by roll number & displays result
mainMenu()	Menu-driven interface using loops & switch case
Exception Handling Demonstrated

InputMismatchException

ArrayIndexOutOfBoundsException

Custom InvalidMarksException

Use of:

throw

throws

try–catch

finally

🧪 Sample Program Interaction
===== Student Result Management System =====
1. Add Student
2. Show Student Details
3. Exit
Enter your choice: 1

Enter Roll Number: 101
Enter Student Name: Alice
Enter marks for subject 1: 85
Enter marks for subject 2: 92
Enter marks for subject 3: 88

Student added successfully.
Returning to main menu...

===== Student Result Management System =====
Enter your choice: 2
Enter Roll Number to search: 101

Roll Number: 101
Student Name: Alice
Marks: 85 92 88
Average: 88.33
Result: Pass
Search completed.

===== Student Result Management System =====
Enter your choice: 1
Enter Roll Number: 102
Enter Student Name: Bob
Enter marks for subject 1: -10

Error: Invalid marks for subject 1: -10
Returning to main menu...

Enter your choice: 3
Exiting program. Thank you!

🧩 Technologies Used

Java 8+

OOP Principles

Custom Exception Handling

Arrays

Scanner Class

Control Structures (if, loops, switch)

🏆 Evaluation Rubric (10 Marks)
Criterion	Marks	Description
Exception Handling	2	Use of try–catch, throw, throws, finally
Custom Exception	2	Correct design & usage of InvalidMarksException
Validation Logic	1	Accurate mark validation (0–100)
Functionality	2	Add & Show operations working
Code Modularity	1	Clean classes & methods
Scanner Handling	1	Proper closure / use of finally
Readability & Comments	1	Clear code & documentation
▶️ How to Run the Program
1. Compile
javac StudentResultSystem.java

2. Run
java StudentResultSystem

📤 Submission Instructions

Submit individually via GitHub

Upload GitHub link to LMS (https://lms.krmangalam.edu.in/
)

Deadline: 15th October 2025

Must follow assignment copy format

AI tools are strictly prohibited in handwritten submission

👨‍💻 Author

Sabir
Roll No. 2501011308
B.Tech CS (Core), Section D
K.R. Mangalam University
