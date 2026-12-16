# Employee Payroll System (Java)

A console-based **Employee Payroll Management System** built in Java to demonstrate core Object-Oriented Programming (OOP) concepts, Collections, and Custom Exception Handling.

## Features
- **Different Employee Types:** Supports both Full-Time (base salary + bonus) and Part-Time (hourly rate × hours worked) employees.
- **Dynamic Payroll Calculation:** Automatically calculates final salaries based on employee type using runtime polymorphism.
- **Input Validation:** Prevents negative salaries, bonuses, or working hours using a custom exception (`InvalidSalaryException`).
- **Centralized Storage:** Manages multiple employee records dynamically using `ArrayList`.

## OOP & Java Concepts Used
- **Inheritance:** `FullTimeEmployee` and `PartTimeEmployee` extend the base `Employee` class.
- **Polymorphism (Method Overriding):** Overriding `calculateSalary()` in each subclass for specific pay logic.
- **Encapsulation:** Securing employee data using `private` and `protected` access modifiers.
- **Collections Framework:** Storing and iterating over employee objects with `ArrayList<Employee>`.
- **Exception Handling:** Custom checked exception (`InvalidSalaryException`) with `try-catch` blocks.

## Sample Output
```text
=== Employee Payroll Details ===
ID: 101 | Name: Ananya | Final Salary: ₹58000.0
ID: 102 | Name: Karthik | Final Salary: ₹20000.0
ID: 103 | Name: Priya | Final Salary: ₹70000.0
