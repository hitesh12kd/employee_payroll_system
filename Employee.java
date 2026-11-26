import java.util.Locale;

public class Employee {
    private String id;
    private String name;
    private String department;
    private double basicSalary;
    private double allowance;
    private double deduction;

    public Employee(String id, String name, String department,
                    double basicSalary, double allowance, double deduction) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getAllowance() {
        return allowance;
    }

    public double getDeduction() {
        return deduction;
    }

    public double calculateGrossSalary() {
        return basicSalary + allowance;
    }

    public double calculateNetSalary() {
        return calculateGrossSalary() - deduction;
    }

    // Converts one employee into a line that can be stored in employees.txt.
    public String toFileLine() {
        return id + "|" + name + "|" + department + "|" +
               basicSalary + "|" + allowance + "|" + deduction;
    }

    // Creates an Employee object from one saved line.
    public static Employee fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);

        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid employee record");
        }

        return new Employee(
            parts[0],
            parts[1],
            parts[2],
            Double.parseDouble(parts[3]),
            Double.parseDouble(parts[4]),
            Double.parseDouble(parts[5])
        );
    }

    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.printf(Locale.US, "Basic Salary: Rs. %.2f%n", basicSalary);
        System.out.printf(Locale.US, "Allowance   : Rs. %.2f%n", allowance);
        System.out.printf(Locale.US, "Deduction   : Rs. %.2f%n", deduction);
        System.out.printf(Locale.US, "Gross Salary: Rs. %.2f%n", calculateGrossSalary());
        System.out.printf(Locale.US, "Net Salary  : Rs. %.2f%n", calculateNetSalary());
    }
}
