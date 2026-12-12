import com.sun.jdi.event.StepEvent;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Dictionary {
    private ArrayList<String> words = new ArrayList<String>();
    private File file = new File("dict.txt");

    public void pushWord(String word) {
        try {
            if (!words.contains(word.toLowerCase())) {
                FileWriter writer = new FileWriter(file, true);
                writer.write(word.toLowerCase() + System.lineSeparator());
                writer.close();
                words.add(word.toLowerCase());
            } else {
                System.out.println("This word is already in your dictionary");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadWords() {
        if (file.exists()) {
            try (Scanner fileReader = new Scanner(file)) {
                while (fileReader.hasNextLine()) {
                    String line = fileReader.nextLine().toLowerCase().trim();
                    if (!line.isEmpty()) {
                        words.add(line);
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public ArrayList<String> getWords() {
        return words;
    }

    public String selectRandomWord() {
        return words.get((int) (Math.random() * (words.size())));
    }

}

