package pr3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Клас для обробки декількох наборів вхідних даних з файлу {@code config.txt}
 * (Частина 2 завдання).
 *
 * <p>Очікуваний формат файлу {@code config.txt}:
 * <pre>
 * N         ← кількість наборів даних (ціле число > 0)
 * x1 y1     ← координати точки 1 набору 1
 * x2 y2     ← координати точки 2 набору 1
 * x3 y3     ← координати точки 3 набору 1
 * x4 y4     ← координати точки 4 набору 1
 * x1 y1     ← координати точки 1 набору 2
 * ...       ← і так далі для кожного набору
 * </pre>
 * </p>
 *
 * <p>Усі результати виводяться у консоль та дублюються у {@code output.txt}.</p>
 */
public class ConfigProcessor {

    /**
     * Зчитує та обробляє всі набори даних з файлу {@code config.txt}.
     *
     * <p>При відсутності файлу або некоректному вмісті виводить повідомлення
     * про помилку і продовжує виконання.</p>
     *
     * @param out {@link PrintWriter}, пов'язаний з output.txt
     */
    public void process(PrintWriter out) {
        Scanner scanner = null;
        try {
            scanner = new Scanner(new File("config.txt"));
            processAllDatasets(scanner, out);
        } catch (FileNotFoundException e) {
            RectangleChecker.printAndWrite(out, "Помилка: файл config.txt не знайдено.");
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    /**
     * Зчитує кількість наборів із першого рядка файлу
     * та послідовно обробляє кожен набір у циклі.
     *
     * @param scanner сканер для читання config.txt
     * @param out     {@link PrintWriter} для output.txt
     */
    private void processAllDatasets(Scanner scanner, PrintWriter out) {
        if (!scanner.hasNextInt()) {
            RectangleChecker.printAndWrite(out,
                "Помилка: config.txt не містить кількості наборів даних.");
            return;
        }

        int datasetCount = scanner.nextInt();

        if (datasetCount <= 0) {
            RectangleChecker.printAndWrite(out,
                "Помилка: кількість наборів даних має бути більше нуля. "
                + "Отримано: " + datasetCount);
            return;
        }

        RectangleChecker.printAndWrite(out,
            "Кількість наборів даних: " + datasetCount);

        // Цикл по всіх наборах
        for (int i = 1; i <= datasetCount; i++) {
            RectangleChecker.printAndWrite(out, "\n--- Набір " + i + " ---");
            processSingleDataset(scanner, out, i);
        }
    }

    /**
     * Зчитує та обробляє один набір із чотирьох точок.
     *
     * <p>Якщо файл містить недостатньо даних або хоча б одна координата
     * від'ємна — виводиться повідомлення про помилку для цього набору,
     * а обробка інших наборів продовжується.</p>
     *
     * @param scanner    сканер для читання config.txt
     * @param out        {@link PrintWriter} для output.txt
     * @param datasetNum порядковий номер набору (для повідомлень про помилки)
     */
    private void processSingleDataset(Scanner scanner, PrintWriter out,
                                       int datasetNum) {
        int x1, y1, x2, y2, x3, y3, x4, y4;

        try {
            x1 = readNextCoord(scanner, datasetNum, "P1.x");
            y1 = readNextCoord(scanner, datasetNum, "P1.y");
            x2 = readNextCoord(scanner, datasetNum, "P2.x");
            y2 = readNextCoord(scanner, datasetNum, "P2.y");
            x3 = readNextCoord(scanner, datasetNum, "P3.x");
            y3 = readNextCoord(scanner, datasetNum, "P3.y");
            x4 = readNextCoord(scanner, datasetNum, "P4.x");
            y4 = readNextCoord(scanner, datasetNum, "P4.y");
        } catch (Exception e) {
            RectangleChecker.printAndWrite(out, "Помилка у наборі " + datasetNum
                + ": " + e.getMessage());
            return;
        }

        if (!RectangleChecker.areCoordinatesValid(x1, y1, x2, y2, x3, y3, x4, y4)) {
            RectangleChecker.printAndWrite(out,
                "Помилка у наборі " + datasetNum
                + ": знайдено від'ємні координати. Набір пропущено.");
            return;
        }

        String result = RectangleChecker.buildResultLine(
            x1, y1, x2, y2, x3, y3, x4, y4);
        RectangleChecker.printAndWrite(out, result);
    }

    /**
     * Зчитує наступне ціле число зі сканера.
     *
     * <p>Якщо наступний токен не є цілим числом або дані закінчились —
     * генерує виключення з описовим повідомленням.</p>
     *
     * @param scanner    сканер для читання
     * @param datasetNum номер набору (для повідомлення про помилку)
     * @param fieldName  назва поля (наприклад, "P1.x") для деталізації помилки
     * @return зчитане ціле число
     * @throws Exception якщо дані відсутні або мають некоректний формат
     */
    private int readNextCoord(Scanner scanner, int datasetNum,
                               String fieldName) throws Exception {
        if (!scanner.hasNextInt()) {
            String detail = scanner.hasNext()
                ? "отримано нечислове значення \"" + scanner.next() + "\""
                : "файл закінчився передчасно";
            throw new Exception("поле " + fieldName + " — " + detail + ".");
        }
        return scanner.nextInt();
    }
}