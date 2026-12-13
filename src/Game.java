import java.util.Scanner;

public class Game {
    private String selectedWord;
    private Scanner scanner;
    private Gallow gallow;

    public void startGame(Dictionary dictionary) {
        System.out.println("game started");
        selectedWord = dictionary.selectRandomWord();
        gallow.initializeGallow(selectedWord);
        printSpacesForSelectedWord();
        gameCore();
    }

    private void gameCore(){
        System.out.println();
    }

    private void printSpacesForSelectedWord() {
        for (int i = 0; i < selectedWord.length(); i++) {
            System.out.print("_ ");
        }
    }
}

