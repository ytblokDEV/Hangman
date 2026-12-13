import java.util.ArrayList;

public class Gallow {
    private int wrongGuesses = 0;
    private final int allowedGuesses = 7;
    private String selectedWord;
    private ArrayList<Character> lettersInSelectedWord = new ArrayList<Character>();
    private ArrayList<Character> lettersNotInSelectedWord = new ArrayList<Character>();
    private char[] selectedWordLetters;

    public void initializeGallow(String secretWord){
        selectedWord = secretWord;
        selectedWordLetters = selectedWord.toCharArray();
    }

    public ArrayList<Character> getLettersInSelectedWord() {
        return lettersInSelectedWord;
    }

    public ArrayList<Character> getLettersNotInSelectedWord() {
        return lettersNotInSelectedWord;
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
        if (guess.equalsIgnoreCase(selectedWord)){
            System.out.println("You won!");
        } else {
            System.out.println("This word doesn't match the selected one");
            wrongGuesses++;
        }
    }

    private void charGuessValidation(char guess) {
        for(char c: selectedWordLetters) {
            if (c == guess){
                lettersInSelectedWord.add(c);
                System.out.println(c);
            }
        }
    }

}
