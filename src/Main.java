// Main.java
public class Main {
    public static void main(String[] args) {
        // Create Address objects
        Address empAddress = new Address("Mumbai", "Maharashtra", "400001");
        Address studAddress = new Address("Pune", "Maharashtra", "411001");

        // Create Employee object
        Employee emp = new Employee("Tejas", 25, empAddress, 101, "Software Engineer", 75000);
        System.out.println("=== Employee Information ===");
        emp.displayInfo();
        emp.applyForLeave();

        System.out.println();

        // Create Student object
        Student stud = new Student("Rahul", 20, studAddress, 501, "A+");
        System.out.println("=== Student Information ===");
        stud.displayInfo();
    }
}
