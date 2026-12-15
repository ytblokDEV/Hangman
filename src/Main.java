import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Dictionary dictionary = new Dictionary();
        dictionary.loadWords();
        Game game = new Game();
        while (true) {
            System.out.println("Type: \"add\" to add words to your dictionary or \"check\" to see your words or \"play\" to start or \"exit\"");
            String buffer = scanner.nextLine();
            switch (buffer.toLowerCase()){
                case "add":
                    dictionary.pushWord(scanner.nextLine());
                    continue;
                case "check":
                    System.out.println(dictionary.getWords());
                    continue;
                case "play":
                    game.startGame(dictionary);
                    continue;
                case "exit":
                    return;
                default:
                    System.out.println("This isn't a valid input try again");
                    continue;
            }
        }
    }
}