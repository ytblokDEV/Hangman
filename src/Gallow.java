import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Gallow {
    private int attemptsLeft = 7;
    private String selectedWord;
    private boolean win = false;
    char[] wordState;
    public int getAttemptsLeft(){return attemptsLeft;}
    private List<Character> guessedLetters = new ArrayList<>();

    public void initializeGallow(String secretWord){
        guessedLetters.clear();
        win = false;
        attemptsLeft = 7;
        selectedWord = secretWord;
        wordState = new char[selectedWord.length()];
        Arrays.fill(wordState,'_');
        System.out.println(wordState);
    }


    public void guess(String guess) {
            if (guess.length() > 1) {
                stringGuessValidation(guess);
            } else if (guess.length() == 1) {
                charGuessValidation(guess.toCharArray()[0]);
            } else {
                System.out.println("This is not a valid guess");
            }
            if (win){
                attemptsLeft = 0;
            }
        }

    public boolean isWin(){return win;}

    private void stringGuessValidation(String guess) {
        if (guess.equalsIgnoreCase(selectedWord)){
            System.out.println("You won!");
            win = true;
        } else {
            attemptsLeft--;
            System.out.println("No match! Attempts left: " + attemptsLeft);
        }
    }

    private void charGuessValidation(char guess) {
        if (guessedLetters.contains(guess)){
            System.out.println("you already guessed this letter");
            return;
        }
        guessedLetters.add(guess);
        boolean hit = false;
        for (int i = 0; i < selectedWord.length(); i++) {
            if (selectedWord.charAt(i) == guess) {
                wordState[i] = guess;
                hit = true;
            }
        }
        if (!hit) {
            attemptsLeft--;
            System.out.println("No match! Attempts left: " + attemptsLeft);
        }
        System.out.println(wordState);
        winCheck();
        if (attemptsLeft == 0){
            System.out.println("The secret word was: " + selectedWord);
        }
    }

    private void winCheck(){
        if (!String.valueOf(wordState).contains("_")){
            System.out.println("you won!");
            win = true;
        }
    }

}
