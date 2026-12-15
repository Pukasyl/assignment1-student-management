# Assignment 1: Object-Oriented Student Management System

**Author:** Nurasyl Zhuamagzin · **Group:** BDA2605 · **Course:** Object-Oriented Programming

## A. Project Overview

This project is a small console application written in Java that models a university student-management system. It consists of three files:

|File|Purpose|
|-|-|
|`Student.java`|Models a single student (name, ID, major, GPA, credits) with validated state.|
|`Course.java`|Models a course that holds an **array of `Student` objects** (composition).|
|`Main.java`|Driver program: creates objects, modifies them, prints results and runs array-processing tasks.|

**Goals:** practice Java fundamentals and the core OOP principles (encapsulation, abstraction, data hiding) and work with arrays of objects.

**How learned topics are integrated**

* **Data types and variables:** `String`, `int`, `double`, `boolean`, constants (`HONORS\_THRESHOLD`, `MAX\_GPA`).
* **Conditions:** validation in setters, `isHonors()`, index checks in `addStudent`.
* **Loops:** `for`/for-each loops to compute averages, maximums, counts and sums.
* **Arrays:** `Student\[]` inside `Course` and in `Main` for the Part 2 tasks.
* **Classes and objects:** constructors, instance methods, `toString()`.
* **Encapsulation and data hiding:** all fields are `private`; access only via getters/setters with validation.
* **Composition:** a `Course` *has* a `Student\[]`.

## B. Class Descriptions

### Student

**Private fields:** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** `Student(String name, String id, String major)` — sets name/id/major (validated) and initializes `gpa = 0.0`, `credits = 0`.

**Methods**

* Getters and setters for all fields. Setters validate input and throw `IllegalArgumentException` for invalid data (empty strings, GPA outside 0.0–4.0, negative credits).
* `addCredits(int c)` — increases credits; `c` must be positive.
* `updateGPA(double newGPA)` — sets the GPA (validated).
* `isHonors()` — returns `true` if `gpa >= 3.5`.
* `toString()` — readable description of the student.

### Course

**Private fields:** `courseName`, `instructor`, `students\[]`.

**Constructor:** `Course(String courseName, String instructor, int size)` — creates an empty `Student\[size]`.

**Methods**

* `addStudent(Student s, int index)` — inserts a student; prints an error and returns `false` for a null student, an out-of-range index or an occupied slot.
* `courseAverageGPA()` — average GPA of enrolled students (ignores empty slots; `0.0` for an empty course).
* `highestCreditStudent()` — student with the most credits (or `null`).
* `toString()` — course summary with enrolled students.

**Composition:** `Course` holds an array of `Student` objects. Students are created independently and *added to* the course, and the course uses their public API (`getGpa()`, `getCredits()`) instead of touching their private fields.

### Main (Part 2 static methods)

* `static Student getTopStudent(Student\[] arr)` — student with the highest GPA.
* `static int countHonors(Student\[] arr)` — number of honors students.
* `static int totalCredits(Student\[] arr)` — sum of all credits.

## C. Instructions to Compile and Run

```bash
git clone https://github.com/Pukasyl/assignment1-student-management.git
cd assignment1-student-management/src
javac \*.java
java Main
```

Requires JDK 11 or newer (`java -version`, `javac -version`).

## D. Screenshots

Program output:

!\[Program output](docs/screenshots/output.png)

> Replace the image above with your own screenshot of the terminal after running `java Main`.
> A text copy of the expected output is in \[`docs/output.txt`](docs/output.txt).

## E. Reflection

In this assignment I learned how to design a small system out of cooperating classes. I practiced keeping every field private, validating data in setters, and exposing behaviour through meaningful methods such as `addCredits` and `isHonors`. I also learned how arrays of objects work, including that unused slots are `null`, so every loop must check for `null` before calling methods.



