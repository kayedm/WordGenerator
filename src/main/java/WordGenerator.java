import java.io.File;
import java.util.Scanner;

/**
 * This program checks how many words are contains in all combinations of letters of a specified length.
 */
public class WordGenerator {

    /**
     * This method takes in a length from the user, hands it to an object that reads a text file with a list of words,
     * creating a list of words with the specified length from the user. The word list is handed to another object that
     * creates every combination of letters from the specified length of the user, and returns a list with
     * words that are in the word list.
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter a number");

        while (!input.hasNextInt()) {
            System.out.println("Please enter a valid number");
            input.next();
        }

        int length = input.nextInt();
        int combos = (int) Math.pow(26, length);

        File file = new File("words_alpha.txt");
        FileLoader fileLoader = new FileLoader(file, length);

        LetterComboGenerator generator = new LetterComboGenerator(length, fileLoader.returnContents());
        generator.generateLetterCombos(new char[length], 0);

        System.out.println("There are " + generator.returnLetterCombos().size() + " words in words_alpha.txt out of " + combos + " combos.");

    }

}
