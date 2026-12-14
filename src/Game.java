import java.util.HashSet;
import java.util.Scanner;

public class Game {
    private String selectedWord;
    private Scanner scanner = new Scanner(System.in);
    private Gallow gallow = new Gallow();

    public void startGame(Dictionary dictionary) {
        System.out.println("game started");
        selectedWord = dictionary.selectRandomWord();
        gallow.initializeGallow(selectedWord);
        printSpacesForSelectedWord();
        gameCore();
    }

    private void gameCore() {
        while (gallow.getAttemptsLeft() > 0) {
            System.out.println("write a letter to check it or word to take a guess");
            gallow.guess(scanner.nextLine().toLowerCase());
        }
    }

    private void printSpacesForSelectedWord() {
        for (int i = 0; i < selectedWord.length(); i++) {
            System.out.print("_ ");
        }
    }
}

