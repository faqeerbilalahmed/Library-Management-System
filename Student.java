// Student.java
// Child class - extends Person (demonstrates INHERITANCE)
// Also demonstrates METHOD OVERRIDING (Polymorphism)


public class Student extends Person {

    // Student-specific private fields (Encapsulation)
    private String studentId;
    private String department;
    private String issuedBookId; // stores the ID of book currently issued by the student

    // Constructor calling parent constructor using super()
    public Student(String studentId, String name, int age, String email, String department) {
        super(name, age, email); // Call the parent class constructor
        this.studentId = studentId;
        this.department = department;
        this.issuedBookId = "None"; // No book issued initially
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getIssuedBookId() {
        return issuedBookId;
    }

    public void setIssuedBookId(String issuedBookId) {
        this.issuedBookId = issuedBookId;
    }

    public boolean hasIssuedBook() {
        return !issuedBookId.equals("None");
    }


    // METHOD OVERRIDING - overrides getDetails() from Person class
    // This is POLYMORPHISM - same method name, different behavior


    @Override

    public String getDetails() {
        return "ID: " + studentId +
               " | Name: " + getName() +
               " | Age: " + getAge() +
               " | Dept: " + department +
               " | Email: " + getEmail() +
               " | Issued Book: " + issuedBookId;
    }

    @Override
    
    public String toString() {
        return getDetails();
    }

    // Convert student data to a single line for saving in file
    public String toFileString() {
        return studentId + "," + getName() + "," + getAge() + "," + getEmail() + "," + department + "," + issuedBookId;
    }
}
