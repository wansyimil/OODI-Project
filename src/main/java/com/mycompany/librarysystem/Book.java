package oodiproject;

public class Book {

    private int bookID;
    private String genre;
    private String author;
    private String title;
    private boolean isAvailable;
    private String bookCondition;
    private String shelfLocation;

    public Book(int bookID, String genre, String author,
            String title, String shelfLocation) {

        this.bookID = bookID;
        this.genre = genre;
        this.author = author;
        this.title = title;
        this.shelfLocation = shelfLocation;

        isAvailable = true;
        bookCondition = "Good";
    }

    public void updateStatus(boolean status) {
        isAvailable = status;
    }

    public void updateCondition(String condition) {
        bookCondition = condition;
    }

    public String getDetails() {
        return "Book ID: " + bookID
                + "\nTitle: " + title
                + "\nAuthor: " + author
                + "\nGenre: " + genre
                + "\nAvailable: " + isAvailable
                + "\nCondition: " + bookCondition
                + "\nShelf Location: " + shelfLocation;
    }

    // GETTERS

    public int getBookID() {
        return bookID;
    }

    public String getGenre() {
        return genre;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getBookCondition() {
        return bookCondition;
    }

    public String getShelfLocation() {
        return shelfLocation;
    }

    // SETTERS

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setShelfLocation(String shelfLocation) {
        this.shelfLocation = shelfLocation;
    }
}