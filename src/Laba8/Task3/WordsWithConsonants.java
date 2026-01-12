package Laba8.Task3;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class WordsWithConsonants {
    private static final String INPUT_FILE = "text.txt";
    private static final String OUTPUT_FILE = "result.txt";

    private static final String CONSONANTS = "бвгджзйклмнпрстфхцчшщБВГДЖЗЙКЛМНПРСТФХЦЧШЩ";

    public static void extractWords() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(INPUT_FILE), StandardCharsets.UTF_8));
             PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(OUTPUT_FILE), StandardCharsets.UTF_8))) {

            String line;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] words = line.split("\\s+");
                StringBuilder consonantWords = new StringBuilder();
                int count = 0;

                for (String word : words) {
                    String cleanWord = word.replaceAll("^[^а-яА-ЯёЁ]+|[^а-яА-ЯёЁ]+$", "");

                    if (!cleanWord.isEmpty() && CONSONANTS.indexOf(cleanWord.charAt(0)) != -1) {
                        consonantWords.append(cleanWord).append(" ");
                        count++;
                    }
                }

                if (count > 0) {
                    pw.println("Строка " + lineNumber + " (" + count + " слов): " + consonantWords.toString().trim());
                }
            }

            System.out.println("Данные успешно обработаны и записаны в " + OUTPUT_FILE);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
