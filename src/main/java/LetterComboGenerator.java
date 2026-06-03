import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Generates a list of letter combinations with a specified length,
 * and checks them against a given list of words.
 */
public class LetterComboGenerator {

    Set<String> dictionary;
    private List<String> matchingWords = new ArrayList<>();
    private int length;

    /**
     * Sets the length and the word list.
     *
     * @param length The length of the letter combinations
     * @param words  The word list
     */
    LetterComboGenerator(int length, List<String> words) {
        this.length = length;
        this.dictionary = new HashSet<>(words);
    }

    /**
     * Generates letter combinations and adds them to a list if it's in the word list.
     *
     * @param chars The combination of letters
     * @param index The position of the in {@code chars} to be filled
     */
    void generateLetterCombos(char[] chars, int index) {

        if (index == length) {

            String word = new String(chars);

            if (dictionary.contains(word)) {
                matchingWords.add(word);
            }
            return;
        }

        for (char c = 'a'; c <= 'z'; c++) {
            chars[index] = c;
            generateLetterCombos(chars, index + 1);
        }
    }

    /**
     * Returns a list of all matching words found.
     *
     * @return List of matching words
     */
    List<String> returnLetterCombos() {
        return matchingWords;
    }

}
