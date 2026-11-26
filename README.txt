EMPLOYEE PAYROLL MANAGEMENT SYSTEM
===================================

Requirements
------------
- Java JDK 8 or later
- A terminal / command prompt

Files
-----
Employee.java              Employee data and salary calculations
EmployeePayrollSystem.java Menu, operations, and file handling
employees.txt              Created automatically to store records

How to compile
--------------
Open a terminal in this folder and run:

    javac Employee.java EmployeePayrollSystem.java

How to run
----------
    java EmployeePayrollSystem

How it works
------------
1. Choose Add Employee and enter an employee ID, name, department,
   basic salary, allowance, and deduction.
2. The program checks that the ID is unique and deduction does not
   exceed gross salary.
3. The employee record is saved to employees.txt.
4. Choose View, Search, or Generate Salary Slip to use the saved data.
5. Choose Delete to remove a record.
6. Close and run the program again. Existing records are loaded from file.

Salary formulas
---------------
Gross Salary = Basic Salary + Allowance
Net Salary   = Gross Salary - Deduction

Storage format
--------------
Each employee is stored as one line, with fields separated by |.
Do not enter the | character in text fields.

Important
---------
Keep employees.txt in the same folder from which you run the program.
This is a simple academic demonstration, not a production payroll or
tax-compliance system.
