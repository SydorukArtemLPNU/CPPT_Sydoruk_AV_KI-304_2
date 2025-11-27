package KI304.Sydoruk.lab6;

/**
 * Клас Book представляє книгу з назвою та кількістю сторінок.
 */
public class Book implements Comparable<Book> {
    private String title;
    private int pages;

    /**
     * Конструктор для створення книги.
     *
     * @param title назва книги
     * @param pages кількість сторінок
     */
    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public int compareTo(Book other) {
        return Integer.compare(this.pages, other.pages);
    }

    @Override
    public String toString() {
        return String.format("Книга: %s (%d стор.)", title, pages);
    }
}
