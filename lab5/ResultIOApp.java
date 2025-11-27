package KI304.Sydoruk.lab5;

import KI304.Sydoruk.lab4.ExpressionCalculator;
import java.io.IOException;
import java.util.Scanner;

/**
 * Програма для тестування класу ResultIO.
 * Демонструє запис і зчитування результатів у текстовому та двійковому форматах.
 */
public class ResultIOApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpressionCalculator calculator = new ExpressionCalculator();
        ResultIO io = new ResultIO();

        try {
            System.out.print("Введіть значення x: ");
            double x = scanner.nextDouble();

            // Обчислення результату
            double result = calculator.calculate(x);
            System.out.println("Результат обчислення: " + result);

            // === Запис у текстовий файл ===
            String textFile = "result_text.txt";
            io.writeText(result, textFile);
            System.out.println("Результат записано у текстовий файл.");

            // === Зчитування з текстового файлу ===
            double readText = io.readText(textFile);
            System.out.println("Зчитано з текстового файлу: " + readText);

            // === Запис у двійковий файл ===
            String binFile = "result_bin.dat";
            io.writeBinary(result, binFile);
            System.out.println("Результат записано у двійковий файл.");

            // === Зчитування з двійкового файлу ===
            double readBin = io.readBinary(binFile);
            System.out.println("Зчитано з двійкового файлу: " + readBin);

        } catch (IOException e) {
            System.out.println("Помилка вводу/виводу: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка обчислення: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
