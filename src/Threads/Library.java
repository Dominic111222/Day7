package Threads;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();

    // Getter
    public List<Book> getBooks() {
        return books;
    }

    // Add Book with validation
    public void addBook(String title) {

        // 🔥 IMPORTANT (for your test cases)
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid title");
        }

        books.add(new Book(title, STATUS.AVAILABLE));
    }

    // Borrow Book
    public void borrowBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equals(title)) {
                if (b.getStatus() == STATUS.AVAILABLE) {
                    b.setStatus(STATUS.BOOKED);
                }
                return;
            }
        }
    }
}