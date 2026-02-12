import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryManagerTest {

    private LibraryManager manager;
    private Book book;

    @BeforeEach
    void setUp() {
        manager = new LibraryManager();
        book = new Book("Java", "James", "123", 2020);
    }

    @Test
    void testAddBook() {
        manager.addBook(book);
        assertEquals(1, manager.getTotalBooks());
    }

    @Test
    void testDuplicateISBN() {
        manager.addBook(book);
        assertThrows(IllegalArgumentException.class, () ->
                manager.addBook(book)
        );
    }

    @Test
    void testGetBookByIsbn() {
        manager.addBook(book);
        Book found = manager.getBookByIsbn("123");
        assertEquals("Java", found.getTitle());
    }

    @Test
    void testUpdateBook() {
        manager.addBook(book);
        manager.updateBook("123", "Advanced Java", "James Gosling", 2023);

        Book updated = manager.getBookByIsbn("123");
        assertEquals("Advanced Java", updated.getTitle());
    }

    @Test
    void testRemoveBook() {
        manager.addBook(book);
        manager.removeBook("123");
        assertEquals(0, manager.getTotalBooks());
    }

    @Test
    void testRemoveNonExistingBook() {
        assertThrows(IllegalArgumentException.class, () ->
                manager.removeBook("999")
        );
    }
}
