package PayrollSystem;
import java.util.ArrayList;

class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}


class Employee {
    private int empId;
    private String name;
    protected double baseSalary;

    public Employee(int empId, String name, double baseSalary) throws InvalidSalaryException {
        if (baseSalary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative for employee: " + name);
        }
        this.empId = empId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public void displayDetails() {
        System.out.println("ID: " + empId + " | Name: " + name + " | Final Salary: ₹" + calculateSalary());
    }
}


class FullTimeEmployee extends Employee {
    private double bonus;

    public FullTimeEmployee(int empId, String name, double baseSalary, double bonus) throws InvalidSalaryException {
        super(empId, name, baseSalary);
        if (bonus < 0) {
            throw new InvalidSalaryException("Bonus cannot be negative for employee: " + name);
        }
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}


class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int empId, String name, int hoursWorked, double hourlyRate) throws InvalidSalaryException {
        super(empId, name, 0); 
        if (hoursWorked < 0 || hourlyRate < 0) {
            throw new InvalidSalaryException("Hours worked or hourly rate cannot be negative for: " + name);
        }
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}


public class PayrollSystem {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        try {
            
            employees.add(new FullTimeEmployee(101, "Ananya", 50000, 8000));
            employees.add(new PartTimeEmployee(102, "Karthik", 40, 500));
            employees.add(new FullTimeEmployee(103, "Priya", 60000, 10000));

            
        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("=== Employee Payroll Details ===");
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}