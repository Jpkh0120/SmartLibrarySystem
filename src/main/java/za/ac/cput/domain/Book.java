
package za.ac.cput.domain;

/**
 * Represents a book in the library catalogue.
 * Stores book information and manages the number
 * of available copies for borrowing and returning.
 */
public class Book {
    private String bookId;
    private String title;
    private String author;
    private String ISBN;
    private String genre;
    private int yearPublished;
    private int totalCopies;
    private int availableCopies;

    /**
     * Creates a new book with all copies initially available.
     *
     * @param bookId unique identifier of the book
     * @param title title of the book
     * @param author author of the book
     * @param ISBN International Standard Book Number
     * @param genre category of the book
     * @param yearPublished publication year
     * @param totalCopies total number of book copies
     */
    public Book(String bookId, String title, String author, String ISBN, String genre, int yearPublished, int totalCopies) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.genre = genre;
        this.yearPublished = yearPublished;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    /**
     * Checks whether at least one copy is available.
     *
     * @return true if available copies are greater than zero
     */
    public boolean checkAvailability() {
        return availableCopies > 0;
    }

    /**
     * Prints a message indicating that the book has been
     * added to the catalogue.
     * This method does not perform repository operations.
     */
    public void addToCatalogue() {
        System.out.println("Book added to catalogue: " + title);
    }

    /**
     * Updates the title and author of the book.
     *
     * @param title updated book title
     * @param author updated book author
     */
    public void updateDetails(String title, String author) {
        this.title = title;
        this.author = author;
        System.out.println("Book details updated.");
    }

    /**
     * Prints a message indicating that the book has been
     * removed from the catalogue.
     * This method does not perform repository operations.
     */
    public void removeFromCatalogue() {
        System.out.println("Book removed from catalogue: " + title);
    }

    /**
     * Decreases the number of available copies by one
     * when at least one copy is available.
     */
    public void decrementAvailableCopies() {
        if (availableCopies > 0) availableCopies--;
    }

    /**
     * Increases the number of available copies by one
     * without exceeding the total number of copies.
     */
    public void incrementAvailableCopies() {
        if (availableCopies < totalCopies) availableCopies++;
    }

    public String getBookId() {
        return bookId; }

    public String getTitle() {
        return title; }

    public void setTitle(String title) {
        this.title = title; }

    public String getAuthor() {
        return author; }

    public void setAuthor(String author) {
        this.author = author; }

    public String getISBN() {
        return ISBN; }

    public String getGenre() {
        return genre; }

    public int getYearPublished() {
        return yearPublished; }

    public int getTotalCopies() {
        return totalCopies; }

    public int getAvailableCopies() {
        return availableCopies; }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies; }
}
