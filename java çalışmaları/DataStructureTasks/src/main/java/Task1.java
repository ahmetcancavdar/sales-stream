import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Task1{
    static final class Book {
        private final String title;
        private final String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle()  { return title; }
        public String getAuthor() { return author; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Book)) return false;
            Book b = (Book) o;
            return Objects.equals(title, b.title) &&
                    Objects.equals(author, b.author);
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, author);
        }

        @Override
        public String toString() {
            return "Book{title='" + title + "', author='" + author + "'}";
        }
    }

    public static void main(String[] args) {
        Map<Book, String> shelf = new HashMap<>();
        Book book1 = new Book("Moby Dick", "Herman Melville");
        shelf.put(book1, "A-101");

        // icerik olarak aynı ikinci nesne
        Book book2 = new Book("Moby Dick", "Herman Melville");

        // equals/hashCode duzgunse ayni anahtar gibi davranir ve bulunur:
        String location = shelf.get(book2);
        System.out.println("Raf konumu (book2 ile arama): " + location);
    }
}
