package mid_.battle;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

public class mini_game {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean success = playRhythmEvent(sc);
        System.out.println("\nResult: " + (success ? "SUCCESS" : "FAILURE"));
        // Do NOT close sc here if the main program still needs input
    }

    // Returns true if all hits are successful, false if any miss occurs
    public static boolean playRhythmEvent(Scanner sc) {
        // try-with-resources ensures terminal is closed
        try (Terminal terminal = TerminalBuilder.builder().system(true).build()) {
            Random rng = new Random();

            int rounds = 3 + rng.nextInt(2);  // 3–4 rounds
            long window = 1500;                // ms timing window

            System.out.println("Get ready! Press SPACE when you see \"NOW!\"");
            sleepFor(1000);

            for (int i = 1; i <= rounds; i++) {
                System.out.println("\nRound " + i + "/" + rounds);

                long delay = 700 + rng.nextInt(800);
                sleepFor(delay);

                System.out.println("NOW!");
                long targetTime = System.currentTimeMillis();

                int ch = -1;
                try {
                    ch = terminal.reader().read(); // may throw IOException
                } catch (IOException e) {
                    System.out.println("I/O error while reading key: " + e.getMessage());
                    return false; // treat as failure
                }
                long pressTime = System.currentTimeMillis();
                long diff = Math.abs(pressTime - targetTime);

                if(diff==0){
                    System.out.println("✘ MISS (" + diff + "ms)");
                    return false;
                }

                // If not SPACE or outside timing window -> fail
                if (ch != ' ' || diff > window) {
                    System.out.println("✘ MISS (" + diff + "ms)");
                    return false;
                }

                System.out.println("✔ HIT (" + diff + "ms)");
            }

            // All rounds hit
            return true;

        } catch (IOException e) {
            // Terminal couldn't be opened
            System.out.println("Failed to open terminal: " + e.getMessage());
            return false;
        }
    }

    // Renamed to avoid conflict with Object.wait()
    private static void sleepFor(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }
}
