// Book.java
// Represents a book in the library
// Demonstrates ENCAPSULATION (private fields + getters/setters)


public class Book {

    // Private fields - only accessible through getters/setters (Encapsulation)

    private String bookId;
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable; // true = available, false = issued


    // Constructor - called when creating a new Book object
    
    public Book(String bookId, String title, String author, String genre) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true; // Every new book is available by default
    }

    // ---- Getters ----
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // ---- Setters ----
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }



    // Returns a formatted string showing book details
    
    public String getDetails() {
        String status = isAvailable ? "Available" : "Issued";
        return "Book ID: " + bookId +
               " | Title: " + title +
               " | Author: " + author +
               " | Genre: " + genre +
               " | Status: " + status;
    }

    @Override
    public String toString() {
        return getDetails();
    }

    
    // Convert book data to a single line for saving in file
    public String toFileString() {
        return bookId + "," + title + "," + author + "," + genre + "," + isAvailable;
    }
}
