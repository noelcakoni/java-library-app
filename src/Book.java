public class Book {
    private static int nextId = 1;
    private final int id;
    private String title;
    private String author;
    private boolean borrowed;

    public Book(String title, String author) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return borrowed; }

    public void borrow() { this.borrowed = true; }
    public void giveBack() { this.borrowed = false; }

    @Override
    public String toString() {
        return String.format("#%d — \"%s\" by %s [%s]",
                id, title, author, (borrowed ? "BORROWED" : "AVAILABLE"));
    }
}