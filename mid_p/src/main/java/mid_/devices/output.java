package mid_.devices;

import java.util.Scanner;

public class output {
    Scanner scanner = new Scanner(System.in);
    public void display(String text)
    {
        System.out.println(text);
    }

    public void displayf(String text, String b, int a)
    {
        System.out.printf(text, b, a);
    }

    public void clearScreen()
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    public void waitForEnter() {
    System.out.println("Press ENTER to continue...");
    scanner.nextLine();
}

}
