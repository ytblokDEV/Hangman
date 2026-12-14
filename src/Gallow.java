import java.util.Arrays;

public class Gallow {
    private int attemptsLeft = 7;
    private String selectedWord;
    private boolean win = false;
    char[] wordState;
    public int getAttemptsLeft(){return attemptsLeft;}

    public void initializeGallow(String secretWord){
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
            winCheck();
        }

    public boolean isWin(){return win;}

    private void stringGuessValidation(String guess) {
        if (guess.equalsIgnoreCase(selectedWord)){
            System.out.println("You won!");
        } else {
            System.out.println("This word doesn't match the selected one");
            attemptsLeft--;
        }
    }

    private void charGuessValidation(char guess) {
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
    }

    private void winCheck(){
        if (!String.valueOf(wordState).contains("_")){
            System.out.println("you won!");
        }
    }

}
