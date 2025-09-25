import java.util.*;

// Book class
class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issue() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }

    @Override
    public String toString() {
        return title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
    }
}

// User class
class User {
    private String name;
    private List<Book> issuedBooks;

    public User(String name) {
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void issueBook(Book book) {
        issuedBooks.add(book);
    }

    public void returnBook(Book book) {
        issuedBooks.remove(book);
    }

    public List<Book> getIssuedBooks() {
        return issuedBooks;
    }
}

// Library class
class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void showBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void issueBook(String title, User user) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title) && !b.isIssued()) {
                b.issue();
                user.issueBook(b);
                System.out.println(user.getName() + " issued " + title);
                return;
            }
        }
        System.out.println("Book not available!");
    }

    public void returnBook(String title, User user) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title) && b.isIssued()) {
                b.returnBook();
                user.returnBook(b);
                System.out.println(user.getName() + " returned " + title);
                return;
            }
        }
        System.out.println("This book was not issued!");
    }
}

// Main class to test
public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        User user1 = new User("Alice");

        // Add books
        library.addBook(new Book("Java Basics", "James"));
        library.addBook(new Book("Python 101", "Guido"));
        library.addBook(new Book("C++ Primer", "Bjarne"));

        System.out.println("Available books:");
        library.showBooks();

        // Issue book
        library.issueBook("Java Basics", user1);

        // Show issued books
        System.out.println("\n" + user1.getName() + " has:");
        for (Book b : user1.getIssuedBooks()) {
            System.out.println(b);
        }

        // Return book
        library.returnBook("Java Basics", user1);

        System.out.println("\nAvailable books after return:");
        library.showBooks();
    }
}

