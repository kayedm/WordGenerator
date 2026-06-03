import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads a files contents, creates and returns a list of words from the file..
 */
public class FileLoader {
    private List<String> contents = new ArrayList<>();

    /**
     * Reads a given file line by line and adds the text content to a list.
     * @param file The file to be parsed.
     * @param length The length a word must be to be added to the list of words.
     */
    FileLoader(File file, int length) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.length() == length) {
                    contents.add(line);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the list of words from the loaded file.
     *
     * @return List of words
     */
    List<String> returnContents() {
        return contents;
    }

}
