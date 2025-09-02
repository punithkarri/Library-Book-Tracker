import java.util.Scanner;

/**
 * Executor class serves as the driver class for the Library Book Tracker system.
 * Contains the main method and provides an interactive menu-driven interface.
 * Demonstrates all library operations with proper exception handling.
 * Shows practical application of DSA concepts in a real-world scenario.
 */
public class Executor {
    private static Library library;
    private static Scanner scanner;
    private static int nextBookId = 1; // Auto-incrementing book ID for easy testing
    
    public static void main(String[] args) {
        // Initialize the library system
        library = new Library();
        scanner = new Scanner(System.in);
        
        // Add sample data to demonstrate functionality
        initializeSampleData();
        
        System.out.println("=== WELCOME TO LIBRARY BOOK TRACKER ===");
        System.out.println("A Java-based library management system");
        System.out.println("Demonstrating DSA concepts with HashMap and LinkedList\n");
        
        // Main program loop
        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getValidIntegerInput("Enter your choice (1-7): ");
                
                switch (choice) {
                    case 1:
                        addNewBook();
                        break;
                    case 2:
                        removeBook();
                        break;
                    case 3:
                        searchBookById();
                        break;
                    case 4:
                        searchBookByTitle();
                        break;
                    case 5:
                        displayAllBooks();
                        break;
                    case 6:
                        showDataStructureInfo();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Thank you for using Library Book Tracker!");
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1 and 7.");
                }
                
                // Pause to show results
                if (running) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine(); // Wait for user input
                }
                
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                System.out.println("Please try again.\n");
                scanner.nextLine(); // Clear the scanner buffer
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu with all available operations
     */
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           MAIN MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. Add a new book");
        System.out.println("2. Remove a book");
        System.out.println("3. Search book by ID (O(1) - HashMap)");
        System.out.println("4. Search book by title (O(n) - LinkedList)");
        System.out.println("5. Display all books (O(n) - LinkedList)");
        System.out.println("6. Show DSA analysis");
        System.out.println("7. Exit");
        System.out.println("=".repeat(50));
    }
    
    /**
     * Adds sample books to demonstrate the system functionality
     * This method showcases the addBook operation with various book types
     */
    private static void initializeSampleData() {
        System.out.println("Initializing library with sample data...\n");
        
        try {
            // Sample books demonstrating different genres and authors
            Book book1 = new Book(nextBookId++, "The Great Gatsby", "F. Scott Fitzgerald");
            Book book2 = new Book(nextBookId++, "To Kill a Mockingbird", "Harper Lee");
            Book book3 = new Book(nextBookId++, "1984", "George Orwell");
            Book book4 = new Book(nextBookId++, "Pride and Prejudice", "Jane Austen");
            Book book5 = new Book(nextBookId++, "The Hobbit", "J.R.R. Tolkien");
            Book book6 = new Book(nextBookId++, "The Great Gatsby", "F. Scott Fitzgerald"); // Duplicate title for testing
            
            // Add books to library
            library.addBook(book1);
            library.addBook(book2);
            library.addBook(book3);
            library.addBook(book4);
            library.addBook(book5);
            library.addBook(book6);
            
            // Mark one book as unavailable to show status management
            library.updateBookAvailability(3, false);
            
            System.out.println("Sample data initialization completed!\n");
            
        } catch (Exception e) {
            System.out.println("Error initializing sample data: " + e.getMessage());
        }
    }
    
    /**
     * Handles adding a new book with user input validation
     * Demonstrates exception handling and input validation
     */
    private static void addNewBook() {
        System.out.println("\n=== ADD NEW BOOK ===");
        
        try {
            System.out.print("Enter book title: ");
            String title = scanner.nextLine().trim();
            
            if (title.isEmpty()) {
                System.out.println("Error: Title cannot be empty!");
                return;
            }
            
            System.out.print("Enter book author: ");
            String author = scanner.nextLine().trim();
            
            if (author.isEmpty()) {
                System.out.println("Error: Author cannot be empty!");
                return;
            }
            
            // Create and add the book
            Book newBook = new Book(nextBookId, title, author);
            library.addBook(newBook);
            nextBookId++; // Increment for next book
            
        } catch (Exception e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }
    
    /**
     * Handles removing a book by ID
     * Shows the removeBook operation in action
     */
    private static void removeBook() {
        System.out.println("\n=== REMOVE BOOK ===");
        
        if (library.isEmpty()) {
            System.out.println("Library is empty. No books to remove.");
            return;
        }
        
        int id = getValidIntegerInput("Enter the ID of the book to remove: ");
        library.removeBook(id);
    }
    
    /**
     * Handles searching for a book by ID
     * Demonstrates O(1) HashMap lookup efficiency
     */
    private static void searchBookById() {
        System.out.println("\n=== SEARCH BOOK BY ID (O(1) - HashMap) ===");
        
        if (library.isEmpty()) {
            System.out.println("Library is empty. No books to search.");
            return;
        }
        
        int id = getValidIntegerInput("Enter the book ID to search: ");
        long startTime = System.nanoTime(); // Measure performance
        library.searchBookById(id);
        long endTime = System.nanoTime();
        
        System.out.println("Search completed in " + (endTime - startTime) + " nanoseconds");
    }
    
    /**
     * Handles searching for books by title
     * Shows O(n) linear search functionality in LinkedList
     */
    private static void searchBookByTitle() {
        System.out.println("\n=== SEARCH BOOK BY TITLE (O(n) - LinkedList) ===");
        
        if (library.isEmpty()) {
            System.out.println("Library is empty. No books to search.");
            return;
        }
        
        System.out.print("Enter the book title to search: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be empty!");
            return;
        }
        
        long startTime = System.nanoTime(); // Measure performance
        library.searchBookByTitle(title);
        long endTime = System.nanoTime();
        
        System.out.println("Search completed in " + (endTime - startTime) + " nanoseconds");
    }
    
    /**
     * Displays all books in the library
     * Shows the displayAllBooks operation with LinkedList traversal
     */
    private static void displayAllBooks() {
        System.out.println("\n=== DISPLAY ALL BOOKS (O(n) - LinkedList) ===");
        library.displayAllBooks();
    }
    
    /**
     * Shows data structure analysis and performance insights
     * Demonstrates the DSA concepts used in this implementation
     */
    private static void showDataStructureInfo() {
        System.out.println("\n=== DATA STRUCTURE ANALYSIS ===");
        library.showDataStructureInfo();
        
        System.out.println("\n--- Performance Comparison ---");
        System.out.println("HashMap vs LinkedList for different operations:");
        System.out.println("• Search by ID: HashMap O(1) vs LinkedList O(n)");
        System.out.println("• Search by Title: Both O(n) - linear search required");
        System.out.println("• Add book: Both O(1)");
        System.out.println("• Remove by ID: HashMap O(1) vs LinkedList O(n)");
        System.out.println("• Display all: LinkedList O(n) - maintains insertion order");
        
        System.out.println("\n--- Why This Design? ---");
        System.out.println("• HashMap: Fast ID-based operations (search, remove)");
        System.out.println("• LinkedList: Maintains insertion order for display");
        System.out.println("• Trade-off: Extra space for better time complexity");
    }
    
    /**
     * Utility method to get valid integer input from user
     * Demonstrates input validation and exception handling
     * @param prompt The prompt message to display
     * @return Valid integer input from user
     */
    private static int getValidIntegerInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer!");
            }
        }
    }
}

