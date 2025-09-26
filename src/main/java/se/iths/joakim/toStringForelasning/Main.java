package se.iths.joakim.toStringForelasning;

public class Main {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();
        UI ui = new UI();

        Application application = new Application(bookDAO, ui);
        application.startApplication();
    }
}
