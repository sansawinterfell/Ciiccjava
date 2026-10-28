public class Book {
    private String title;
    private String author;
    private int yearPublished;
    private double price;

    public Book(String title, String author, int yearPublished, double price) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.price = price;
}
@Override
    public String toString() {
        // Formats the price to exactly 2 decimal places with a $ sign
        return String.format("Title: '%s', Author: %s, Year Published: %d, Price: $%.2f", 
                             title, author, yearPublished, price);
    }
}