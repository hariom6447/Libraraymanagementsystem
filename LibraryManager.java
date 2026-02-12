import java.util.*;

public class LibraryManager {

    private final Map<String, Book> bookMap;

    public LibraryManager() {
        this.bookMap = new HashMap<>();
    }

    // CREATE
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (bookMap.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Book with same ISBN already exists");
        }

        bookMap.put(book.getIsbn(), book);
    }

    // READ
    public Book getBookByIsbn(String isbn) {
        return bookMap.get(isbn);
    }

    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(new ArrayList<>(bookMap.values()));
    }

    // UPDATE
    public void updateBook(String isbn, String newTitle, String newAuthor, int newYear) {

        Book book = bookMap.get(isbn);

        if (book == null) {
            throw new IllegalArgumentException("Book not found");
        }

        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        book.setPublicationYear(newYear);
    }

    // DELETE
    public void removeBook(String isbn) {

        if (!bookMap.containsKey(isbn)) {
            throw new IllegalArgumentException("Book not found");
        }

        bookMap.remove(isbn);
    }

    public int getTotalBooks() {
        return bookMap.size();
    }
}
