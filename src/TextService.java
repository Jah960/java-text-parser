import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// does all the work on the lines (same idea as TransactionService)
public class TextService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("[\\w.+-]+@[\\w-]+\\.[\\w.]+");
    private static final Pattern DATE_PATTERN = Pattern.compile("\\b(\\d{4}-\\d{2}-\\d{2}|\\d{1,2}/\\d{1,2}/\\d{4})\\b");

    // boring words we dont want in the top words
    private static final Set<String> STOP_WORDS = Set.of(
            "the", "a", "an", "and", "or", "to", "of", "in", "on", "for",
            "is", "are", "was", "it", "at", "by", "with", "this", "that", "be");

    private List<TextLine> lines;

    public TextService(List<TextLine> lines){
        this.lines = lines;
    }

    public int getLineCount(){
        return lines.size();
    }

    public int getWordCount(){
        int total = 0;

        for(TextLine line : lines){
            for(String word : splitWords(line.getText())){
                total++;
            }
        }
        return total;
    }

    // finds every email and keeps which line it was on
    public List<String> getEmails(){
        return findMatches(EMAIL_PATTERN);
    }

    public List<String> getDates(){
        return findMatches(DATE_PATTERN);
    }

    // counts every word then keeps only the top ones
    public Map<String, Integer> getTopWords(int limit){
        Map<String, Integer> countByWord = new HashMap<>();

        for(TextLine line : lines){
            for(String word : splitWords(line.getText())){
                String lower = word.toLowerCase();

                if(!STOP_WORDS.contains(lower) && lower.length() > 2){
                    countByWord.put(lower, countByWord.getOrDefault(lower, 0) + 1);
                }
            }
        }

        // sort highest count first
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(countByWord.entrySet());
        sorted.sort((a, b) -> b.getValue() - a.getValue());

        // LinkedHashMap so the order stays sorted
        Map<String, Integer> topWords = new LinkedHashMap<>();
        for(int i = 0; i < Math.min(limit, sorted.size()); i++){
            topWords.put(sorted.get(i).getKey(), sorted.get(i).getValue());
        }
        return topWords;
    }

    // where the user can search for one word and see what lines its on
    public List<TextLine> searchWord(String searchWord){
        List<TextLine> found = new ArrayList<>();

        for(TextLine line : lines){
            if(line.getText().toLowerCase().contains(searchWord.toLowerCase())){
                found.add(line);
            }
        }
        return found;
    }

    // helper for emails and dates so i dont write the same loop twice
    private List<String> findMatches(Pattern pattern){
        List<String> results = new ArrayList<>();

        for(TextLine line : lines){
            Matcher matcher = pattern.matcher(line.getText());
            while(matcher.find()){
                results.add("Line " + line.getLineNumber() + " -> " + matcher.group());
            }
        }
        return results;
    }

    private String[] splitWords(String text){
        String trimmed = text.trim();
        if(trimmed.isEmpty()){
            return new String[0];
        }
        return trimmed.split("[^A-Za-z0-9']+");
    }
}
