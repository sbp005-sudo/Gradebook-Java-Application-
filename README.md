# Gradebook Java Application

A Java console application using Object-Oriented Programming (OOP) principles to manage student profiles, enrollments, and GPA analytics.

## Features

* **Student Profiles:** Manage student data with unique identifiers (`STU###`) and strict validation.
* **Course Management:** Create and track courses with specific codes, titles, and credit hours.
* **Enrollment System:** Register students for classes dynamically.
* **Grade Assignment:** Assign numeric grades (e.g., 4.0, 3.5) to students for their completed courses.
* **GPA Analytics:** 
  * Calculate individual, weighted Student GPAs based on credit hours.
  * Compute the mean GPA for specific courses across all enrolled students.
* **Automated Transcripts:** Generate detailed transcript reports for students showing enrolled courses, grades, credits, and cumulative GPA.

## Architecture

The project is built on three core Java classes:

* `App.java`: The main driver class that initializes dummy data, processes enrollments, triggers grading, and outputs analytics to the console.
* `Course.java`: Represents a university course. Encapsulates course data and enforces validation rules (e.g., positive credit hours).
* `Student.java`: Represents a student entity. Manages a HashMap of registered courses and grades, handling the core logic for GPA calculation.

## Getting Started

### Prerequisites

* Java Development Kit (JDK) 8 or higher installed on your machine.

### Installation & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/student-management-system.git
   cd student-management-system
   ```

2. **Compile the Java source files:**
   ```bash
   javac App.java Course.java Student.java
   ```

3. **Run the application:**
   ```bash
   java App
   ```

## Example Output

```text
GPA of John Doe: 3.5714285714285716
GPA of Jane Smith: 3.75
Mean GPA for CS101: 3.75
************Transcript for John Doe:
Course: Introduction to Computer Science (CS101), Grade: 4.0, Credit Hours: 3
Course: Calculus I (MATH201), Grade: 3.0, Credit Hours: 4
Total GPA: 3.5714285714285716
************
************Transcript for Jane Smith:
Course: World History (HIST301), Grade: 4.0, Credit Hours: 3
Course: Introduction to Computer Science (CS101), Grade: 3.5, Credit Hours: 3
Total GPA: 3.75
************
```
