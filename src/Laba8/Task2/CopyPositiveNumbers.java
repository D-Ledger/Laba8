package Laba8.Task2;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class CopyPositiveNumbers {
    public static final String INPUT_FILE = "input.txt";
    public static final String OUTPUT_FILE = "output.txt";

    public static void copyPositiveNumbers() {

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(INPUT_FILE), StandardCharsets.UTF_8));
             PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(OUTPUT_FILE), StandardCharsets.UTF_8))) {

            br.readLine();

            String secondLine = br.readLine();
            pw.println(secondLine);

            String numbersLine = br.readLine();
            if (numbersLine != null) {
                String[] parts = numbersLine.trim().split("\\s+");
                for (String part : parts) {
                    double num = Double.parseDouble(part);
                    if (num > 0) {
                        pw.println(num);
                    }
                }
            }

            System.out.println("Данные успешно переписаны в файл " + OUTPUT_FILE);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
