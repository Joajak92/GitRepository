package se.iths.joakim.toStringForelasning;

import java.util.List;

public class Application {
    private BookDAO bookDAO;
    private UI ui;

    public Application(BookDAO bookDAO, UI ui) {
        this.bookDAO = bookDAO;
        this.ui = ui;
    }

    public void startApplication() {

        String choice = ui.menu("Tryck 1 för detta, tryck 2 för det andra.");
        List<Book> books = bookDAO.getAllBooks();
    }
}
