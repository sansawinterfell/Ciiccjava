public class Task11 {
   public static void main(String[] args) {
        // Instantiate 3 Book objects with different values
        Book book1 = new Book("1984", "George Orwell", 1949, 14.99);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 1960, 18.50);
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925, 10.25);

        // Print each book's details using the overridden toString() method
        System.out.println("Book 1: " + book1);
        System.out.println("Book 2: " + book2);
        System.out.println("Book 3: " + book3);
    } 
}
