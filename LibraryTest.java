import java.util.List;

/**
 * Lightweight standalone test suite for Library and Book (run with: java -ea LibraryTest).
 */
public class LibraryTest {
    public static void main(String[] args) {
        Library library = new Library();
        assert library.isEmpty() : "New library should be empty";

        Book b1 = new Book(1, "Clean Code", "Robert C. Martin");
        Book b2 = new Book(2, "Effective Java", "Joshua Bloch");
        library.addBook(b1);
        library.addBook(b2);

        assert library.getTotalBooks() == 2 : "Expected 2 books";
        assert library.getBookById(1).equals(b1) : "HashMap lookup should return Book 1";

        List<Book> found = library.searchBookByTitle("effective");
        assert found.size() == 1 && found.get(0).getId() == 2 : "Case-insensitive title search failed";

        assert library.updateBookAvailability(2, false) : "Availability update should succeed";
        assert !library.getBookById(2).isAvailable() : "Book 2 should be unavailable";

        boolean duplicateRejected = false;
        try {
            library.addBook(new Book(1, "Duplicate", "Author"));
        } catch (IllegalArgumentException expected) {
            duplicateRejected = true;
        }
        assert duplicateRejected : "Duplicate ID should throw IllegalArgumentException";

        assert library.removeBook(1) : "Removing existing book should return true";
        assert !library.removeBook(999) : "Removing missing book should return false";
        assert library.getTotalBooks() == 1 : "Expected 1 book remaining";

        System.out.println("ALL LIBRARY BOOK TRACKER TESTS PASSED (7 assertions)");
    }
}
