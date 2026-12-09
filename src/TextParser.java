import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// reads the file and turns every line into a TextLine object
public class TextParser {

    public static List<TextLine> parseLines(Path filePath) throws IOException {
        List<TextLine> lines = new ArrayList<>();

        try(BufferedReader reader = Files.newBufferedReader(filePath)){
            String line;
            int lineNumber = 1;

            while((line = reader.readLine()) != null){
                lines.add(new TextLine(lineNumber, line));
                lineNumber++;
            }
        }

        return lines;
    }
}
