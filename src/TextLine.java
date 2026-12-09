// model for one line of the file (same idea as Transaction in the budget tracker)
public class TextLine {

    private int lineNumber;
    private String text;

    public TextLine(int lineNumber, String text){
        this.lineNumber = lineNumber;
        this.text = text;
    }

    public int getLineNumber(){

        return lineNumber;
    }

    public String getText(){

        return text;
    }

    @Override
    public String toString(){

        return "Line " + lineNumber + ": " + text;
    }
}
