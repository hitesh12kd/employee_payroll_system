import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class EmployeePayrollSystem {
    private static final String FILE_NAME = new File("employees.txt").getAbsolutePath();
    private ArrayList<Employee> employees;
    private Scanner scanner;

    public EmployeePayrollSystem() {
        employees = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadEmployees();
    }

    public static void main(String[] args) {
        EmployeePayrollSystem system = new EmployeePayrollSystem();
        system.run();
    }

    // Displays the menu and runs until the user chooses Exit.
    public void run() {
        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("      EMPLOYEE PAYROLL MANAGEMENT");
            System.out.println("========================================");
            System.out.println("    1. Add Employee");
            System.out.println("    2. View All Employees");
            System.out.println("    3. Search Employee");
            System.out.println("    4. Generate Salary Slip");
            System.out.println("    5. Delete Employee");
            System.out.println("    6. Exit");
            System.out.println("----------------------------------------");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    generateSalarySlip();
                    break;
                case 5:
                    deleteEmployee();
                    break;
                case 6:
                    saveEmployees();
                    System.out.println("Thank you for using the Payroll System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        } while (choice != 6);

        scanner.close();
    }

    // Reads an integer safely, without crashing on invalid input.
    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Reads a non-empty text value. The pipe character is reserved for file
    // storage.
    private String readText(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("This field cannot be empty.");
            } else if (input.contains("|")) {
                System.out.println("Please do not use the | character.");
            } else {
                return input;
            }
        }
    }

    // Reads a non-negative amount.
    private double readAmount(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                double amount = Double.parseDouble(input);
                if (Double.isFinite(amount) && amount >= 0) {
                    return amount;
                }
                System.out.println("Enter an amount of zero or more.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount, for example 25000.");
            }
        }
    }

    private Employee findById(String id) {
        for (Employee employee : employees) {
            if (employee.getId().equalsIgnoreCase(id)) {
                return employee;
            }
        }
        return null;
    }

    // Adds a new employee after checking that the ID is unique.
    private void addEmployee() {
        System.out.println("\n--- Add Employee ---");
        String id = readText("Enter employee ID: ");

        if (findById(id) != null) {
            System.out.println("An employee with this ID already exists.");
            return;
        }

        String name = readText("Enter employee name: ");
        String department = readText("Enter department: ");
        double basic = readAmount("Enter basic salary (Rs.): ");
        double allowance = readAmount("Enter allowance (Rs.): ");
        double deduction = readAmount("Enter deduction (Rs.): ");

        if (deduction > basic + allowance) {
            System.out.println("Deduction cannot be greater than gross salary.");
            return;
        }

        Employee employee = new Employee(id, name, department,
                basic, allowance, deduction);
        employees.add(employee);
        saveEmployees();

        System.out.println("Employee added and saved successfully.");
    }

    // Displays all employees currently loaded in the ArrayList.
    private void viewAllEmployees() {
        System.out.println("\n--- All Employees ---");

        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        for (Employee employee : employees) {
            employee.displayDetails();
        }
        System.out.println("----------------------------------------");
        System.out.println("Total employees: " + employees.size());
    }

    // Searches for one employee using the employee ID.
    private void searchEmployee() {
        System.out.println("\n--- Search Employee ---");
        String id = readText("Enter employee ID: ");
        Employee employee = findById(id);

        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            employee.displayDetails();
        }
    }

    // Prints a focused salary slip for the selected employee.
    private void generateSalarySlip() {
        System.out.println("\n--- Generate Salary Slip ---");
        String id = readText("Enter employee ID: ");
        Employee employee = findById(id);

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("              SALARY SLIP");
        System.out.println("========================================");
        System.out.println("Employee ID : " + employee.getId());
        System.out.println("Name        : " + employee.getName());
        System.out.println("Department  : " + employee.getDepartment());
        System.out.println("----------------------------------------");
        System.out.printf(Locale.US, "Basic Salary : Rs. %10.2f%n",
                employee.getBasicSalary());
        System.out.printf(Locale.US, "Allowance    : Rs. %10.2f%n",
                employee.getAllowance());
        System.out.printf(Locale.US, "Gross Salary : Rs. %10.2f%n",
                employee.calculateGrossSalary());
        System.out.printf(Locale.US, "Deduction    : Rs. %10.2f%n",
                employee.getDeduction());
        System.out.println("----------------------------------------");
        System.out.printf(Locale.US, "NET PAY      : Rs. %10.2f%n",
                employee.calculateNetSalary());
        System.out.println("========================================");
    }

    // Deletes a record and updates the file.
    private void deleteEmployee() {
        System.out.println("\n--- Delete Employee ---");
        String id = readText("Enter employee ID to delete: ");
        Employee employee = findById(id);

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        employees.remove(employee);
        saveEmployees();
        System.out.println("Employee deleted successfully.");
    }

    // Loads saved employee records when the application starts.
    private void loadEmployees() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous data file found. A new one will be created.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    employees.add(Employee.fromFileLine(line));
                } catch (RuntimeException e) {
                    System.out.println("Skipping an invalid record in the data file.");
                }
            }

            System.out.println("Loaded " + employees.size() + " employee record(s).");
        } catch (IOException e) {
            System.out.println("Could not read employee data: " + e.getMessage());
        }
    }

    // Saves the complete current employee list to the text file.
    private void saveEmployees() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee employee : employees) {
                writer.write(employee.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save employee data: " + e.getMessage());
        }
    }
}
