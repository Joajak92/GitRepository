package se.iths.joakim.toStringForelasning;

import java.util.Scanner;

public class UI {
    private Scanner scanner = new Scanner(System.in);

    public String menu(String menu) {
        System.out.println(menu);
        return scanner.nextLine();
    }
}
