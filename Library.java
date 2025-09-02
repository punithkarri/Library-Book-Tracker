import java.util.*;

/**
 * Library class manages a collection of books using efficient data structures.
 * Demonstrates DSA concepts with HashMap for O(1) access and LinkedList for insertion order.
 * This class showcases the trade-off between space and time complexity.
 */
public class Library {
    // Data structures for efficient book management
    private Map<Integer, Book> booksMap;        // HashMap for O(1) ID-based operations
    private LinkedList<Book> booksList;         // LinkedList for insertion order and traversal
    
    /**
     * Constructor initializes both data structures
     * Time Complexity: O(1) - constant time initialization
     */
    public Library() {
        booksMap = new HashMap<>();             // Hash table for fast lookups
        booksList = new LinkedList<>();         // Linked list for ordered traversal
    }
    
    /**
     * Adds a book to the library
     * Time Complexity: O(1) for HashMap put, O(1) for LinkedList addLast
     * @param book The book to add
     * @throws IllegalArgumentException if book is null or ID already exists
     */
    public void addBook(Book book) throws IllegalArgumentException {
        // Input validation - exception handling
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        
        // Check for duplicate ID - O(1) HashMap lookup
        if (booksMap.containsKey(book.getId())) {
            throw new IllegalArgumentException("Book with ID " + book.getId() + " already exists");
        }
        
        // Add to both data structures
        booksMap.put(book.getId(), book);       // O(1) average case - HashMap insertion
        booksList.addLast(book);                // O(1) - LinkedList insertion at end
        
        System.out.println("Book added successfully: " + book.getTitle());
    }
    
    /**
     * Removes a book from the library by ID
     * Time Complexity: O(1) for HashMap removal, O(n) for LinkedList removal
     * @param id The ID of the book to remove
     * @return true if book was removed, false if not found
     */
    public boolean removeBook(int id) {
        // O(1) HashMap lookup to get the book
        Book book = booksMap.get(id);
        if (book == null) {
            System.out.println("Book with ID " + id + " not found");
            return false;
        }
        
        // Remove from both data structures
        booksMap.remove(id);                    // O(1) average case - HashMap removal
        booksList.remove(book);                 // O(n) - LinkedList linear search and removal
        
        System.out.println("Book removed successfully: " + book.getTitle());
        return true;
    }
    
    /**
     * Searches for a book by ID using HashMap for O(1) lookup
     * Time Complexity: O(1) average case - HashMap get operation
     * @param id The ID to search for
     * @return The book if found, null otherwise
     */
    public Book searchBookById(int id) {
        // O(1) HashMap lookup - most efficient search method
        Book book = booksMap.get(id);
        if (book == null) {
            System.out.println("Book with ID " + id + " not found");
        } else {
            System.out.println("Book found: " + book);
        }
        return book;
    }
    
    /**
     * Searches for books by title using linear search in LinkedList
     * Time Complexity: O(n) - must traverse entire LinkedList in worst case
     * @param title The title to search for (case-insensitive)
     * @return List of books with matching title
     */
    public List<Book> searchBookByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Title cannot be empty");
            return new ArrayList<>();
        }
        
        String searchTitle = title.toLowerCase().trim();
        List<Book> foundBooks = new ArrayList<>();
        
        // O(n) linear search through LinkedList
        for (Book book : booksList) {
            if (book.getTitle().toLowerCase().contains(searchTitle)) {
                foundBooks.add(book);
            }
        }
        
        if (foundBooks.isEmpty()) {
            System.out.println("No books found with title containing: " + title);
        } else {
            System.out.println("Found " + foundBooks.size() + " book(s) with title containing: " + title);
            for (Book book : foundBooks) {
                System.out.println("  " + book);
            }
        }
        
        return foundBooks;
    }
    
    /**
     * Displays all books in the library using LinkedList traversal
     * Time Complexity: O(n) - must traverse entire LinkedList
     * Space Complexity: O(1) - only prints, doesn't store additional data
     */
    public void displayAllBooks() {
        if (booksList.isEmpty()) {
            System.out.println("Library is empty. No books available.");
            return;
        }
        
        System.out.println("\n=== LIBRARY CATALOG ===");
        System.out.println("Total books: " + booksList.size());
        System.out.println("------------------------");
        
        // O(n) sequential traversal of LinkedList
        int index = 1;
        for (Book book : booksList) {
            System.out.println(index + ". " + book);
            index++;
        }
        System.out.println("------------------------\n");
    }
    
    /**
     * Gets the total number of books in the library
     * Time Complexity: O(1) - LinkedList size() method
     * @return Number of books
     */
    public int getTotalBooks() {
        return booksList.size();
    }
    
    /**
     * Checks if the library is empty
     * Time Complexity: O(1)
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return booksList.isEmpty();
    }
    
    /**
     * Gets a book by ID without printing messages (for internal use)
     * Time Complexity: O(1) average case - HashMap get operation
     * @param id The book ID
     * @return The book if found, null otherwise
     */
    public Book getBookById(int id) {
        return booksMap.get(id);
    }
    
    /**
     * Updates book availability status
     * Time Complexity: O(1) average case - HashMap get operation
     * @param id The book ID
     * @param available New availability status
     * @return true if updated successfully, false if book not found
     */
    public boolean updateBookAvailability(int id, boolean available) {
        // O(1) HashMap lookup to find the book
        Book book = booksMap.get(id);
        if (book == null) {
            System.out.println("Book with ID " + id + " not found");
            return false;
        }
        
        book.setAvailable(available);
        String status = available ? "available" : "unavailable";
        System.out.println("Book '" + book.getTitle() + "' is now " + status);
        return true;
    }
    
    /**
     * Shows data structure statistics and performance insights
     * Demonstrates the DSA concepts used in this implementation
     */
    public void showDataStructureInfo() {
        System.out.println("\n=== DATA STRUCTURE ANALYSIS ===");
        System.out.println("HashMap size: " + booksMap.size());
        System.out.println("LinkedList size: " + booksList.size());
        System.out.println("\n--- Time Complexity Analysis ---");
        System.out.println("• HashMap operations (search by ID): O(1) average case");
        System.out.println("• LinkedList traversal (display all): O(n)");
        System.out.println("• Title search (linear search): O(n)");
        System.out.println("• Add book: O(1) for both structures");
        System.out.println("• Remove book: O(1) for HashMap, O(n) for LinkedList");
        System.out.println("\n--- Space Complexity ---");
        System.out.println("• Total space: O(n) - storing each book in both structures");
        System.out.println("• Trade-off: Extra space for faster ID-based operations");
    }
}

