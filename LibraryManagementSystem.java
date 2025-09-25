
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    // ===== Book Class =====
    static class Book {
        private String title;
        private String author;
        private boolean isIssued;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
            this.isIssued = false;
        }

        public String getTitle() { return title; }
        public boolean isIssued() { return isIssued; }

        public void issue() { isIssued = true; }
        public void returnBook() { isIssued = false; }

        @Override
        public String toString() {
            return title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
        }
    }

    // ===== User Class =====
    static class User {
        private String name;
        private int id;

        public User(String name, int id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return "User: " + name + " (ID: " + id + ")";
        }
    }

    // ===== Library Class =====
    static class Library {
        private ArrayList<Book> books = new ArrayList<>();

        public void addBook(Book book) {
            books.add(book);
        }

        public void displayBooks() {
            if (books.isEmpty()) {
                System.out.println("No books in the library.");
            } else {
                for (Book b : books) {
                    System.out.println(b);
                }
            }
        }

        public void issueBook(String title) {
            for (Book b : books) {
                if (b.getTitle().equalsIgnoreCase(title)) {
                    if (!b.isIssued()) {
                        b.issue();
                        System.out.println("Book issued: " + b.getTitle());
                    } else {
                        System.out.println("Sorry, book is already issued.");
                    }
                    return;
                }
            }
            System.out.println("Book not found.");
        }

        public void returnBook(String title) {
            for (Book b : books) {
                if (b.getTitle().equalsIgnoreCase(title)) {
                    if (b.isIssued()) {
                        b.returnBook();
                        System.out.println("Book returned: " + b.getTitle());
                    } else {
                        System.out.println("This book was not issued.");
                    }
                    return;
                }
            }
            System.out.println("Book not found.");
        }
    }

    // ===== Main Method =====
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Sample books
        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("Python 101", "Guido van Rossum"));
        library.addBook(new Book("C++ Primer", "Bjarne Stroustrup"));

        System.out.println("=== Library Management System ===");
        int choice;
        do {
            System.out.println("\n1. View Books\n2. Issue Book\n3. Return Book\n4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = sc.nextLine();
                    library.issueBook(issueTitle);
                    break;
                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnTitle);
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

}
