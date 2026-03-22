package Threads;

public class Book {

    private String title;
    private STATUS status;

    // Constructor
    public Book(String title, STATUS status) {
        this.title = title;
        this.status = status;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Getter for status
    public STATUS getStatus() {
        return status;
    }

    // Setter for status
    public void setStatus(STATUS status) {
        this.status = status;
    }
}