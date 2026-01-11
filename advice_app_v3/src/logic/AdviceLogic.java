package logic;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AdviceLogic {

    private static final Random rand = new Random();

    // メイン抽選メソッド
    public static AdviceResult draw() {

        List<String> words = loadWords();
        List<String> engwords = loadEngWords();
        List<String> images = loadImages();
        


        if (words.isEmpty() || engwords.isEmpty() || images.isEmpty()) {
            return new AdviceResult(
                "データが不足しています",
                "Data is missing",
                null
            );
        }

        // ★ 日本語と英語を同じ番号で選ぶ
        int index = rand.nextInt(
            Math.min(words.size(), engwords.size())
        );

        String word = words.get(index);
        String engword = engwords.get(index);
        String imagePath = images.get(rand.nextInt(images.size()));

        return new AdviceResult(word, engword, imagePath);
    }

    // 文言読み込み
    private static List<String> loadWords() {
        List<String> words = new ArrayList<>();

        try {
            InputStream is = AdviceLogic.class
                .getClassLoader()
                .getResourceAsStream("words/words");

            if (is == null) {
                return words;
            }

            BufferedReader br =
                new BufferedReader(new InputStreamReader(is, "UTF-8"));

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    words.add(line);
                }
            }
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return words;
    }

 // 文言読み込み
    private static List<String> loadEngWords() {
        List<String> engwords = new ArrayList<>();

        try {
            InputStream is = AdviceLogic.class
                .getClassLoader()
                .getResourceAsStream("words/words_eng");

            if (is == null) {
                return engwords;
            }

            BufferedReader br =
                new BufferedReader(new InputStreamReader(is));

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    engwords.add(line);
                }
            }
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return engwords;
    }

    // 画像リスト（ファイル名を列挙）
    private static List<String> loadImages() {
        List<String> images = new ArrayList<>();

        // motifs フォルダ内の画像を列挙
        images.add("/motifs/0.jpg");
        images.add("/motifs/1.jpg");
        images.add("/motifs/2.jpg");
        images.add("/motifs/3.jpg");
        images.add("/motifs/4.jpg");
        images.add("/motifs/5.jpg");
        images.add("/motifs/6.jpg");
        images.add("/motifs/7.jpg");
        images.add("/motifs/8.jpg");
        // 必要なだけ追加

        return images;
    }
}
