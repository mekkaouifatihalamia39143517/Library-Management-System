import java.util.ArrayList;

public class Library {
    private static ArrayList<Book> books = new ArrayList<>();

    public static void addBook(Book b) {
        books.add(b);
    }

    public static Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public static ArrayList<Book> getBooks() {
        return books;
    }
}
