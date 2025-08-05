// Employee.java
public class Employee extends Person {
    private int empCode;
    private String designation;
    private float salary;

    // Constructor
    public Employee(String name, int age, Address address, int empCode, String designation, float salary) {
        super(name, age, address); // calling Person constructor
        this.empCode = empCode;
        this.designation = designation;
        this.salary = salary;
    }

    // Getters and Setters
    public int getEmpCode() {
        return empCode;
    }
    public void setEmpCode(int empCode) {
        this.empCode = empCode;
    }

    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public float getSalary() {
        return salary;
    }
    public void setSalary(float salary) {
        this.salary = salary;
    }

    // Method
    public void applyForLeave() {
        System.out.println(getName() + " has applied for leave.");
    }

    // Overridden displayInfo
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Employee Code: " + empCode);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
    }
}
