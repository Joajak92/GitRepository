package se.iths.joakim.toStringForelasning;

import java.util.List;

public class BookDAO {

    private List<Book> books;

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }
}
