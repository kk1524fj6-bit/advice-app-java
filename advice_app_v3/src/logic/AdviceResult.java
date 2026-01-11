package logic;

public class AdviceResult {

    private final String word;
    private final String engWord;
    private final String imagePath;

    public AdviceResult(String word, String engWord, String imagePath) {
        this.word = word;
        this.engWord = engWord;
        this.imagePath = imagePath;
    }

    public String getWord() {
        return word;
    }

    public String getEngWord() {
        return engWord;
    }

    public String getImagePath() {
        return imagePath;
    }
}
