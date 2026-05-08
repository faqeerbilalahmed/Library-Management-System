import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DatabaseHandler {

    private static final String URL =
            "jdbc:mysql://localhost:3306/library_db";

    private static final String USER = "root";

    private static final String PASSWORD = "balakhO@786?";

    public static Connection getConnection() {

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            //System.out.println("Database connected successfully!");

            return conn;

        } catch (Exception e) {

            System.out.println("Connection failed: " + e.getMessage());

            return null;
        }
    }

    public static void saveBook(Book book) {

        String query =
        "INSERT INTO books (book_id, title, author, genre, is_available) VALUES (?, ?, ?, ?, ?)";

        try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, book.getBookId());
            pst.setString(2, book.getTitle());
            pst.setString(3, book.getAuthor());
            pst.setString(4, book.getGenre());
            pst.setBoolean(5, book.isAvailable());

            pst.executeUpdate();

            System.out.println("Book saved to database successfully!");

            pst.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Error saving book: " + e.getMessage());
        }

    }


    public static void saveStudent(Student student) {

        String query =
            "INSERT INTO students (student_id, name, age, email, department, issued_book_id) VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, student.getStudentId());
            pst.setString(2, student.getName());
            pst.setInt(3, student.getAge());
            pst.setString(4, student.getEmail());
            pst.setString(5, student.getDepartment());
            pst.setString(6, student.getIssuedBookId());

            pst.executeUpdate();

            System.out.println("Student saved to database successfully!");

            pst.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Error saving student: " + e.getMessage());
        }
    }

    public static ArrayList<Book> loadBooks() {

        ArrayList<Book> books = new ArrayList<>();

        String query = "SELECT * FROM books";

        try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                String bookId = rs.getString("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String genre = rs.getString("genre");
                boolean isAvailable = rs.getBoolean("is_available");

                Book book = new Book(bookId, title, author, genre);

                book.setAvailable(isAvailable);

                books.add(book);
            }

            rs.close();
            pst.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Error loading books: " + e.getMessage());
        }

        return books;
    }


    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                String studentId = rs.getString("student_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String email = rs.getString("email");
                String department = rs.getString("department");
                String issuedBookId = rs.getString("issued_book_id");

                Student student =
                    new Student(studentId, name, age, email, department);

                student.setIssuedBookId(issuedBookId);

                students.add(student);
            }

            rs.close();
            pst.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;
    }



    public static void updateBookAvailability(String bookId, boolean status) {

        String query =
            "UPDATE books SET is_available = ? WHERE book_id = ?";

        try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            pst.setBoolean(1, status);
            pst.setString(2, bookId);

            pst.executeUpdate();

            pst.close();
            conn.close();

            } catch (Exception e) {

            System.out.println("Error updating book status: " + e.getMessage());
        }
    }



    public static void updateStudentIssuedBook(String studentId, String bookId) {

        String query =
            "UPDATE students SET issued_book_id = ? WHERE student_id = ?";

        try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, bookId);
            pst.setString(2, studentId);

            pst.executeUpdate();

            pst.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Error updating student issued book: " + e.getMessage());
        }
    }



    public static void resetStudentIssuedBook(String studentId) {

        String query =
            "UPDATE students SET issued_book_id = 'None' WHERE student_id = ?";

            try {

            Connection conn = getConnection();

            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, studentId);

            pst.executeUpdate();

            pst.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Error resetting issued book: " + e.getMessage());
        }
    }
}