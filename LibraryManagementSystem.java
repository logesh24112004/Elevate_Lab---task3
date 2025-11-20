import java.util.ArrayList;
import java.util.Scanner;

// --------------------------- Book Class ---------------------------
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    public void issue() { this.isIssued = true; }
    public void returnBook() { this.isIssued = false; }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Title: " + title +
               " | Author: " + author +
               " | Status: " + (isIssued ? "Issued" : "Available");
    }
}

// --------------------------- User Class ---------------------------
class User {
    private int userId;
    private String name;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public boolean hasBorrowed(Book book) {
        return borrowedBooks.contains(book);
    }
}

// --------------------------- Library Class ---------------------------
class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✔ Book added successfully!");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("✔ User added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("❌ No books available.");
            return;
        }
        books.forEach(System.out::println);
    }

    public Book findBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId)
                return b;
        }
        return null;
    }

    public User findUser(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId)
                return u;
        }
        return null;
    }

    // ISSUE BOOK
    public void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }
        if (user == null) {
            System.out.println("❌ User not found!");
            return;
        }
        if (book.isIssued()) {
            System.out.println("❌ Book already issued!");
            return;
        }

        book.issue();
        user.borrowBook(book);
        System.out.println("✔ Book issued successfully!");
    }

    // RETURN BOOK
    public void returnBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null || user == null) {
            System.out.println("❌ Invalid user or book ID!");
            return;
        }
        if (!user.hasBorrowed(book)) {
            System.out.println("❌ User has not borrowed this book!");
            return;
        }

        book.returnBook();
        user.returnBook(book);
        System.out.println("✔ Book returned successfully!");
    }
}

// --------------------------- Main System ---------------------------
public class LibraryManagementSystem{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n====== LIBRARY MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. View Books");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: // Add Book
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2: // Add User
                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    library.addUser(new User(userId, name));
                    break;

                case 3:
                    library.viewBooks();
                    break;

                case 4: // Issue Book
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int uid = sc.nextInt();

                    library.issueBook(bid, uid);
                    break;

                case 5: // Return Book
                    System.out.print("Enter Book ID: ");
                    int rbId = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int ruId = sc.nextInt();

                    library.returnBook(rbId, ruId);
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
