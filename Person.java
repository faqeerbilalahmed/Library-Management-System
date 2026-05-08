// Person.java
// Parent class - demonstrates INHERITANCE
// All people in the system (students, librarians) extend this


public class Person {

    // Private fields - demonstrates ENCAPSULATION

    private String name;
    private int age;
    private String email;

    // Constructor
    
    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // This method will be OVERRIDDEN in the Student class (Polymorphism)

    public String getDetails() {
        return "Name: " + name + " | Age: " + age + " | Email: " + email;
    }

    // toString method for easy printing

    @Override
    
    public String toString() {
        return getDetails();
    }
}
