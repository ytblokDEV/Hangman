import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Dictionary dictionary = new Dictionary();
        dictionary.loadWords();
        int i = 0;
        while (true) {
            String buffer = scanner.nextLine();
            if (buffer.equalsIgnoreCase("exit")) {
                break;
            }
            dictionary.pushWord(buffer);
            System.out.println(dictionary.getWords());
        }
    }
}