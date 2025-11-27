package KI304.Sydoruk.lab5;

import java.io.*;

/**
 * Клас ResultIO реалізує методи для запису та читання результатів
 * у текстовому та двійковому форматах.
 */
public class ResultIO {

    /**
     * Записує результат у текстовий файл.
     *
     * @param result результат обчислення
     * @param filePath шлях до файлу
     * @throws IOException якщо виникає помилка при записі
     */
    public void writeText(double result, String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("Результат: " + result);
        }
    }

    /**
     * Зчитує результат із текстового файлу.
     *
     * @param filePath шлях до файлу
     * @return зчитаний результат
     * @throws IOException якщо виникає помилка при читанні
     */
    public double readText(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            // Очікуємо рядок у форматі "Результат: <число>"
            if (line != null && line.contains(":")) {
                String[] parts = line.split(":");
                return Double.parseDouble(parts[1].trim());
            } else {
                throw new IOException("Некоректний формат текстового файлу.");
            }
        }
    }

    /**
     * Записує результат у двійковий файл.
     *
     * @param result результат обчислення
     * @param filePath шлях до файлу
     * @throws IOException якщо виникає помилка при записі
     */
    public void writeBinary(double result, String filePath) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))) {
            dos.writeDouble(result);
        }
    }

    /**
     * Зчитує результат із двійкового файлу.
     *
     * @param filePath шлях до файлу
     * @return зчитаний результат
     * @throws IOException якщо виникає помилка при читанні
     */
    public double readBinary(String filePath) throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filePath))) {
            return dis.readDouble();
        }
    }
}
