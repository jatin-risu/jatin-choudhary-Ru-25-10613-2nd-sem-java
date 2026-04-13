// LibraryManagementSystem.java
import java.util.ArrayList;
import java.util.Scanner;

// ==================== BOOK CLASS ====================
// Represents a single book in the library
class Book {
    private String title;       // Title of the book
    private String author;      // Author of the book
    private boolean isAvailable; // Availability status (true = available, false = issued)

    // Constructor to initialize a new book
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;  // By default, a new book is available
    }

    // Getter methods to access book details
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }

    // Issue the book if available
    public void issueBook() {
        if (isAvailable) {
            isAvailable = false; // Mark as issued
            System.out.println("Book '" + title + "' issued successfully.");
        } else {
            System.out.println("Sorry! '" + title + "' is already issued.");
        }
    }

    // Return the book if it was issued
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true; // Mark as available again
            System.out.println("Book '" + title + "' returned successfully.");
        } else {
            System.out.println("Book '" + title + "' was not issued.");
        }
    }

    // Display book details in tabular format
    public void displayBook() {
        System.out.printf("%-25s %-20s %-10s\n", 
            title, author, isAvailable ? "Available" : "Issued");
    }
}

// ==================== LIBRARY CLASS ====================
// Represents the library which manages a collection of books
class Library {
    private ArrayList<Book> books; // Dynamic list of books

    // Constructor initializes the library with some sample books
    public Library() {
        books = new ArrayList<>();
        addSampleBooks();
    }

    // Add some default books to the library catalog
    private void addSampleBooks() {
        books.add(new Book("Java Basics", "James Gosling"));
        books.add(new Book("Data Structures", "Robert Lafore"));
        books.add(new Book("Clean Code", "Robert C. Martin"));
        books.add(new Book("The Pragmatic Programmer", "Andrew Hunt"));
        books.add(new Book("Introduction to Algorithms", "Cormen"));
    }

    // Allow user to add a new book dynamically
    public void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book '" + title + "' added successfully.");
    }

    // Search for a book by title (case-insensitive)
    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book; // Return the book if found
            }
        }
        return null; // Return null if not found
    }

    // Issue a book by title
    public void issueBook(String title) {
        Book book = searchBook(title);
        if (book != null) {
            book.issueBook();
        } else {
            System.out.println("Book '" + title + "' not found!");
        }
    }

    // Return a book by title
    public void returnBook(String title) {
        Book book = searchBook(title);
        if (book != null) {
            book.returnBook();
        } else {
            System.out.println("Book '" + title + "' not found!");
        }
    }

    // Display all books in the catalog
    public void displayAllBooks() {
        System.out.println("\n=== LIBRARY CATALOG ===");
        System.out.printf("%-5s %-25s %-20s %-10s\n", "No.", "Title", "Author", "Status");
        System.out.println("-------------------------------------------------------------");
        
        int index = 1;
        for (Book book : books) {
            System.out.printf("%-5d ", index++);
            book.displayBook();
        }
        System.out.println("-------------------------------------------------------------\n");
    }
}

// ==================== MAIN CLASS ====================
// Entry point of the program
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input
        Library library = new Library();          // Create a library object

        System.out.println("=== Welcome to Library Management System ===\n");

        // Infinite loop until user chooses to exit
        while (true) {
            // Display menu options
            System.out.println("1. Display All Books");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Add New Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt(); // Read user choice
            scanner.nextLine();   // Consume newline character

            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;

                case 2:
                    System.out.print("Enter book title to search: ");
                    String searchTitle = scanner.nextLine();
                    Book found = library.searchBook(searchTitle);
                    if (found != null) {
                        System.out.println("\nBook Found!");
                        System.out.println("Title  : " + found.getTitle());
                        System.out.println("Author : " + found.getAuthor());
                        System.out.println("Status : " + (found.isAvailable() ? "Available" : "Issued"));
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = scanner.nextLine();
                    library.issueBook(issueTitle);
                    break;

                case 4:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = scanner.nextLine();
                    library.returnBook(returnTitle);
                    break;

                case 5:
                    System.out.print("Enter new book title: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Enter author name: ");
                    String newAuthor = scanner.nextLine();
                    library.addBook(newTitle, newAuthor);
                    break;

                case 6:
                    System.out.println("Thank you for using Library Management System!");
                    scanner.close(); // Close scanner before exiting
                    return;          // Exit the program

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            System.out.println();  
        }  
    }
}

