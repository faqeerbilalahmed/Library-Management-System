// Main.java
// Entry point of the program - contains the console menu
// Demonstrates EXCEPTION HANDLING for invalid input


import java.util.Scanner;

public class Main {

    // Scanner object to take user input
    static Scanner scanner = new Scanner(System.in);

    // Library object - my main system
    static Library library = new Library();

    public static void main(String[] args) {

        System.out.println("====================================================");
        System.out.println("      Welcome to Library Management System          ");
        System.out.println("====================================================");

        DatabaseHandler.getConnection();

        loadData();

        int choice = 0;

        // Keep showing menu until user chooses to exit (option 11)
        while (choice != 9) {
            displayMenu();

            try {
                // Read the user's menu choice
                choice = Integer.parseInt(scanner.nextLine().trim());

                // Process the choice
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        removeBook();
                        break;
                    case 3:
                        searchBook();
                        break;
                    case 4:
                        library.viewAllBooks();
                        break;
                    case 5:
                        issueBook();
                        break;
                    case 6:
                        returnBook();
                        break;
                    case 7:
                        addStudent();
                        break;
                    case 8:
                        library.viewAllStudents();
                        break;
            
                    case 9:
                        System.out.println("\nThank you for using Library Management System. Goodbye!");
                        break;
                    default:
                        // Handle numbers outside valid range
                        System.out.println("Invalid choice! Please enter a number between 1 and 9.");
                }

            } catch (NumberFormatException e) {
                // Handles non-numeric input (e.g.,when a user types "abc")
                System.out.println("Invalid input! Please enter a valid number.");
                choice = 0; // Reset so loop continues
            }

            System.out.println(); 
// Empty line for spacing to ease the user to handle console screen easily
        }

        scanner.close();
    }

    // =================
    // DISPLAY THE MENU
    // =================
    public static void displayMenu() {
        System.out.println("===== Library Management System =====");

        System.out.println(" 1.  Add Book");
        System.out.println(" 2.  Remove Book");
        System.out.println(" 3.  Search Book");
        System.out.println(" 4.  View All Books");
        System.out.println(" 5.  Issue Book");
        System.out.println(" 6.  Return Book");
        System.out.println(" 7.  Add User (Student)");
        System.out.println(" 8.  View All Users");
        System.out.println(" 9.  Exit");
        System.out.println("=====================================");
        System.out.print("Enter your choice: ");
    }

    // ===========================================
    // BODY OF addBook METHOD FOR ADDING THE BOOK
    // ===========================================
    public static void addBook() {
        System.out.println("\n--- Add New Book ---");

        System.out.print("Enter Book ID (e.g., B001): ");
        String bookId = scanner.nextLine().trim();

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine().trim();

        System.out.print("Enter Genre (e.g., Fiction, Science): ");
        String genre = scanner.nextLine().trim();

        // Validate that fields are not empty
        if (bookId.isEmpty() || title.isEmpty() || author.isEmpty()) {
            System.out.println("Error: Book ID, Title, and Author cannot be empty.");
            return;
        }

        // Create a Book object and add it to the library
        Book newBook = new Book(bookId, title, author, genre);
        library.addBook(newBook);

        DatabaseHandler.saveBook(newBook);

    }

    // ================================================
    // BODY OF removeBook METHOD FOR REMOVING THE BOOK
    // ================================================
    public static void removeBook() {
        System.out.println("\n--- Remove Book ---");
        System.out.print("Enter Book ID to remove: ");
        String bookId = scanner.nextLine().trim();

        if (bookId.isEmpty()) {
            System.out.println("Error: Book ID cannot be empty.");
            return;
        }

        library.removeBook(bookId);
    }

    // ================================================
    // BODY OF searchBook METHOD FOR SEARCHING THE BOOK 
    // ================================================
    public static void searchBook() {
        System.out.println("\n--- Search Book ---");
        System.out.print("Enter Book ID or Title to search: ");
        String keyword = scanner.nextLine().trim();

        if (keyword.isEmpty()) {
            System.out.println("Error: Search keyword cannot be empty.");
            return;
        }

        library.searchBook(keyword);
    }

    // ===================================================
    // BODY OF THE issueBook METHOD FOR ISSUING THE BOOK
    // ===================================================
    public static void issueBook() {
        System.out.println("\n--- Issue Book ---");

        System.out.print("Enter Book ID to issue: ");
        String bookId = scanner.nextLine().trim();

        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        if (bookId.isEmpty() || studentId.isEmpty()) {
            System.out.println("Error: Book ID and Student ID cannot be empty.");
            return;
        }

        library.issueBook(bookId, studentId);
    }

    // ===================================================
    // BODY OF returnBook METHOD FOR RETURNING THE BOOK
    // ===================================================
    public static void returnBook() {
        System.out.println("\n--- Return Book ---");

        System.out.print("Enter Book ID to return: ");
        String bookId = scanner.nextLine().trim();

        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        if (bookId.isEmpty() || studentId.isEmpty()) {
            System.out.println("Error: Book ID and Student ID cannot be empty.");
            return;
        }

        library.returnBook(bookId, studentId);
    }

    // =================================================
    // BODY OF addStudent METHOD FOR ADDING THE STUDENT
    // =================================================
    public static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        System.out.print("Enter Student ID (e.g., S001): ");
        String studentId = scanner.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = 0;
        try {
            age = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a number.");
            return;
        }

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();

        if (studentId.isEmpty() || name.isEmpty()) {
            System.out.println("Error: Student ID and Name cannot be empty.");
            return;
        }

        // Create a Student object (inherits from Person) and add to library
        Student newStudent = new Student(studentId, name, age, email, department);
        
        library.addStudent(newStudent);

        DatabaseHandler.saveStudent(newStudent);
    }

    // ===============================================
    // BODY OF THE METHOD saveData() FOR SAVING DATA
    // ===============================================
    public static void saveData() {
        System.out.println("Database version coming soon...");
    }

    // ================================================
    // BODY OF loadData() METHOD FOR LOADING THE DATA
    // ================================================
    public static void loadData() {

        System.out.println("\n--- Loading Data from Database ---");

        library.setBooks(DatabaseHandler.loadBooks());

        library.setStudents(DatabaseHandler.loadStudents());

        System.out.println("Books and students loaded successfully!");
    }
}
