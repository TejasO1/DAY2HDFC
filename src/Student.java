// Student.java
public class Student extends Person {
    private int rollNo;
    private String grade;

    // Constructor
    public Student(String name, int age, Address address, int rollNo, String grade) {
        super(name, age, address);
        this.rollNo = rollNo;
        this.grade = grade;
    }

    // Getters and Setters
    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Overridden displayInfo
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Grade: " + grade);
    }
}
