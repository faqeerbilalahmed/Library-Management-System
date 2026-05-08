// Library.java
// Core class - contains all library operations
// Demonstrates COLLECTIONS (ArrayList) and business logic


import java.util.ArrayList;

public class Library {

    // ArrayLists to store books and students (COLLECTIONS)

    private ArrayList<Book> books;
    private ArrayList<Student> students;

    // Constructor - initializes the lists

    public Library() {
        books    = new ArrayList<>();
        students = new ArrayList<>();
    }

    // ================
    // BOOK OPERATIONS
    // ================

    // Add a new book to the library
    public void addBook(Book book) {
        // Check if book with same ID already exists
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(book.getBookId())) {
                System.out.println("Error: A book with ID '" + book.getBookId() + "' already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    // Method removeBook() is used to Remove a book by its ID
    public void removeBook(String bookId) {
        Book bookToRemove = findBookById(bookId);

        if (bookToRemove == null) {
            System.out.println("Error: No book found with ID '" + bookId + "'");
            return;
        }

        if (!bookToRemove.isAvailable()) {
            System.out.println("Error: This book is currently issued. It cannot be removed.");
            return;
        }

        books.remove(bookToRemove);
        System.out.println("Book removed: " + bookToRemove.getTitle());
    }

    // Search for a book by ID or title (case-insensitive)

    public void searchBook(String keyword) {
        System.out.println("\n--- Search Results for: \"" + keyword + "\" ---");
        boolean found = false;

        for (Book book : books) {
            // Check if keyword matches book ID or is part of title
            if (book.getBookId().equalsIgnoreCase(keyword) ||
                book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println(book.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found matching: " + keyword);
        }
    }

    // Display all books in the library

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println("\n========== ALL BOOKS (" + books.size() + " total) ==========");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i).getDetails());
        }
        System.out.println("=============================================");
    }

    // Issue a book to a student

    public void issueBook(String bookId, String studentId) {
        // Find the book
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: No book found with ID '" + bookId + "'");
            return;
        }

        // Check if book is available

        if (!book.isAvailable()) {
            System.out.println("Error: Book '" + book.getTitle() + "' is already issued to someone else.");
            return;
        }

        // Find the student

        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: No student found with ID '" + studentId + "'");
            return;
        }

        // Check if student already has a book

        if (student.hasIssuedBook()) {
            System.out.println("Error: Student '" + student.getName() + "' already has book ID: " + student.getIssuedBookId());
            System.out.println("Please return that book first.");
            return;
        }

        // Issue the book

        book.setAvailable(false);
        student.setIssuedBookId(bookId);

        DatabaseHandler.updateBookAvailability(bookId, false);

        DatabaseHandler.updateStudentIssuedBook(studentId, bookId);

        System.out.println("Book issued successfully!");
        System.out.println("  Book   : " + book.getTitle());
        System.out.println("  Student: " + student.getName());
    }

    // Return a book from a student

    public void returnBook(String bookId, String studentId) {
        // Find the book
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: No book found with ID '" + bookId + "'");
            return;
        }

        // Find the student

        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: No student found with ID '" + studentId + "'");
            return;
        }

        // Check if this student actually has this book

        if (!student.getIssuedBookId().equalsIgnoreCase(bookId)) {
            System.out.println("Error: Student '" + student.getName() + "' does not have book ID '" + bookId + "'");
            return;
        }

        // Return the book

        book.setAvailable(true);
        student.setIssuedBookId("None");

        DatabaseHandler.updateBookAvailability(bookId, true);

        DatabaseHandler.resetStudentIssuedBook(studentId);


        System.out.println("Book returned successfully!");
        System.out.println("  Book   : " + book.getTitle());
        System.out.println("  Student: " + student.getName());
    }

    // =====================
    // STUDENT OPERATIONS
    // =====================

    // Add a new student to the system
    public void addStudent(Student student) {

        // Check for duplicate student ID
        
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(student.getStudentId())) {
                System.out.println("Error: A student with ID '" + student.getStudentId() + "' already exists!");
                return;
            }
        }
        students.add(student);
        System.out.println("Student added successfully: " + student.getName());
    }

    // Display all registered students

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered in the system.");
            return;
        }

        System.out.println("\n========== ALL STUDENTS (" + students.size() + " total) ==========");
        for (int i = 0; i < students.size(); i++) {
            // This calls getDetails() - which is OVERRIDDEN in Student class (Polymorphism)
            System.out.println((i + 1) + ". " + students.get(i).getDetails());
        }
        System.out.println("================================================");
    }

    // =============================================
    // HELPER METHODS (private - internal use only)
    // =============================================

    // Find a book by its ID - returns null if not found
    private Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                return book;
            }
        }
        return null;
    }

    // Find a student by their ID - returns null if not found
    private Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }
        return null;
    }
    

    // ============================================================
    // GETTERS for books and students lists (used by FileHandler)
    // ============================================================

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    // Set books list (used when loading from file)
    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    // Set students list (used when loading from file)
    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }
}
