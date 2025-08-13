import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
    }

    public List<Book> listAll() {
        return new ArrayList<>(books);
    }

    public List<Book> searchByTitle(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public Book findById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public boolean borrow(int id) {
        Book b = findById(id);
        if (b == null || b.isBorrowed()) return false;
        b.borrow();
        return true;
    }

    public boolean giveBack(int id) {
        Book b = findById(id);
        if (b == null || !b.isBorrowed()) return false;
        b.giveBack();
        return true;
    }
}