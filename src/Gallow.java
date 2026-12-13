public class Gallow {
    private int wrongGuesses = 0;
    private final int allowedGuesses = 7;
    private String selectedWord;

    public void initializeGallow(String secretWord){
        selectedWord = secretWord;
    }

    public void guess(String guess) {
        if (guess.length() > 1) {
            stringGuessValidation(guess);
        } else if (guess.length() == 1) {
            charGuessValidation(guess.toCharArray()[0]);
        } else {
            System.out.println("This is not a valid guess");
        }
    }

    private void stringGuessValidation(String guess) {
    }

    private void charGuessValidation(char guess) {
    }

}
