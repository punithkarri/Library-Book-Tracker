/**
 * Book class represents a book in the library system.
 * Demonstrates encapsulation with private fields and public methods.
 * This class serves as a data model for book entities.
 */
public class Book {
    // Private fields - encapsulation principle
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;
    
    /**
     * Constructor to initialize a book with all properties
     * @param id Unique identifier for the book
     * @param title Title of the book
     * @param author Author of the book
     */
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // New books are available by default
    }
    
    // Getter methods - controlled access to private fields
    public int getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    // Setter methods - controlled modification of book state
    public void setId(int id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    
    /**
     * Override toString method to provide meaningful string representation
     * Useful for displaying book information in console output
     */
    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Not Available";
        return String.format("ID: %d | Title: %s | Author: %s | Status: %s", 
                           id, title, author, status);
    }
    
    /**
     * Override equals method to compare books based on ID
     * Essential for HashMap operations and book comparison
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return id == book.id;
    }
    
    /**
     * Override hashCode method to maintain consistency with equals
     * Critical for HashMap operations - books with same ID have same hash
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

