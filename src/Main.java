import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Enter the file name: ");
            String fileName = scanner.nextLine().trim();
            Path filePath = Path.of(fileName);

            List<TextLine> lines = TextParser.parseLines(filePath);

            TextService service = new TextService(lines);

            System.out.println("Lines: " + service.getLineCount());
            System.out.println("Words: " + service.getWordCount());

            System.out.println("\nEmails found:");
            for(String email : service.getEmails()){
                System.out.println(email);
            }

            System.out.println("\nDates found:");
            for(String date : service.getDates()){
                System.out.println(date);
            }

            Map<String, Integer> topWords = service.getTopWords(5);

            System.out.println("\nTop words:");
            for(Map.Entry<String, Integer> entry : topWords.entrySet()){
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

            //where the user can search for a word
            System.out.println("\nEnter a word to search for: ");
            String searchWord = scanner.nextLine().trim();

            List<TextLine> found = service.searchWord(searchWord);
            System.out.println("Found on " + found.size() + " line(s):");
            for(TextLine line : found){
                System.out.println(line);
            }

            scanner.close();
        }
        catch(Exception e){
            System.out.println("Error reading the file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
