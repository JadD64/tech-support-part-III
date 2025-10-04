/**
 * The {@code WordCounter} class tracks how often each word appears
 * in the user's input. It is used as part of the technical support
 * system to keep usage statistics for different words entered by the user.
 * 
 * Words are stored in a map with their corresponding counts.
 * This data can be used later to analyze which words were not recognized
 * by the {@link Responder}.
 *
 * @author Your Name
 * @version 1.0
 */
import java.util.HashMap;
import java.util.HashSet;

public class WordCounter
{
    // Associate each word with a count.
    private final HashMap<String, Integer> counts;

    /**
     * Create a WordCounter
     */
    public WordCounter()
    {
        counts = new HashMap<>();
    }
    
    /**
     * Update the usage count of all words in input.
     * @param input A set of words entered by the user.
     */
    public void addWords(HashSet<String> input)
    {
        for(String word : input) {
            int counter = counts.getOrDefault(word, 0);
            counts.put(word, counter + 1);
        }
    }
    
    /**
     * Prints the counts of words that are not already known keywords
     * in the provided {@link Responder}'s response map.
     *
     * @param responder the {@code Responder} whose keywords are used
     * to determine which words are considered known
     */
    public void countGoodbyes(Responder responder) {
        HashMap<String, String> known = responder.getResponseMap();
        for (String word : counts.keySet()) {
            if (!known.containsKey(word)) {
            System.out.println(word + ": " + counts.get(word));
    }
    }
    }
}
 