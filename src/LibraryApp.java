import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seed();
        System.out.println("==== Library Management System (Java, Console) ====");
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addBook();
                case "2" -> listBooks();
                case "3" -> searchByTitle();
                case "4" -> searchByAuthor();
                case "5" -> borrow();
                case "6" -> giveBack();
                case "0" -> running = false;
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("""
                ------------------------------
                1) Add book
                2) List all books
                3) Search by title
                4) Search by author
                5) Borrow a book
                6) Return a book
                0) Exit
                """);
    }

    private static void addBook() {
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        library.addBook(title, author);
        System.out.println("Book added.");
    }

    private static void listBooks() {
        List<Book> all = library.listAll();
        if (all.isEmpty()) {
            System.out.println("No books in the catalog.");
            return;
        }
        all.forEach(System.out::println);
    }

    private static void searchByTitle() {
        System.out.print("Title contains: ");
        String q = scanner.nextLine().trim();
        List<Book> results = library.searchByTitle(q);
        if (results.isEmpty()) {
            System.out.println("No matches.");
            return;
        }
        results.forEach(System.out::println);
    }

    private static void searchByAuthor() {
        System.out.print("Author contains: ");
        String q = scanner.nextLine().trim();
        List<Book> results = library.searchByAuthor(q);
        if (results.isEmpty()) {
            System.out.println("No matches.");
            return;
        }
        results.forEach(System.out::println);
    }

    private static void borrow() {
        System.out.print("Enter book id to borrow: ");
        int id = parseInt(scanner.nextLine());
        if (id < 0) { System.out.println("Invalid id."); return; }
        boolean ok = library.borrow(id);
        System.out.println(ok ? "Borrowed." : "Cannot borrow (not found or already borrowed).");
    }

    private static void giveBack() {
        System.out.print("Enter book id to return: ");
        int id = parseInt(scanner.nextLine());
        if (id < 0) { System.out.println("Invalid id."); return; }
        boolean ok = library.giveBack(id);
        System.out.println(ok ? "Returned. Thank you!" : "Cannot return (not found or not borrowed).");
    }

    private static int parseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void seed() {
        library.addBook("Clean Code", "Robert C. Martin");
        library.addBook("Effective Java", "Joshua Bloch");
        library.addBook("Design Patterns", "Erich Gamma et al.");
    }
}