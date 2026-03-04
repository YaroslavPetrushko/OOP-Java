package pr3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Головний клас програми. Точка входу.
 *
 * <p>Програма перевіряє, чи утворюють чотири точки прямокутник.
 * Вхідні дані зчитуються виключно з файлів — введення з клавіатури не використовується.</p>
 *
 * <h2>Частина 1</h2>
 * <p>Зчитує координати чотирьох точок з файлу {@code input.txt} та виводить результат
 * у консоль і файл {@code output.txt}.</p>
 *
 * <p>Очікуваний формат {@code input.txt} — вісім невід'ємних цілих чисел
 * (по два на кожну точку, через пробіл або з нового рядка):
 * <pre>
 * x1 y1
 * x2 y2
 * x3 y3
 * x4 y4
 * </pre>
 * </p>
 *
 * <h2>Частина 2</h2>
 * <p>Передає обробку декількох наборів класу {@link ConfigProcessor},
 * який зчитує дані з {@code config.txt}.</p>
 *
 * <p>Всі результати виводяться у консоль та дублюються у {@code output.txt}.</p>
 */
public class MainClass {

    /**
     * Точка входу програми.
     *
     * <p>Відкриває {@code output.txt} для запису (з перезаписом),
     * запускає обробку Частини 1, потім Частини 2.</p>
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        PrintWriter outputWriter = null;
        try {
            outputWriter = new PrintWriter(new FileWriter("output.txt", false));

            // Частина 1
            RectangleChecker.printAndWrite(outputWriter,
                "Частина 1: зчитування з input.txt");

            processInputFile(outputWriter);

            // Частина 2
            RectangleChecker.printAndWrite(outputWriter, "");
            RectangleChecker.printAndWrite(outputWriter,
                "Частина 2: зчитування з config.txt");

            ConfigProcessor configProcessor = new ConfigProcessor();
            configProcessor.process(outputWriter);

            RectangleChecker.printAndWrite(outputWriter, "\nРоботу завершено.");

        } catch (IOException e) {
            System.err.println("Критична помилка: не вдалося відкрити output.txt — "
                + e.getMessage());
        } finally {
            if (outputWriter != null) {
                outputWriter.close();
            }
        }
    }

 	/**
     * Зчитує чотири точки з файлу {@code input.txt} та перевіряє умову прямокутника.
     *
     * <p>При відсутності файлу або помилці формату виводить повідомлення про помилку.</p>
     *
     * @param out {@link PrintWriter}, пов'язаний з output.txt
     */
    private static void processInputFile(PrintWriter out) {
        Scanner scanner = null;
        try {
            scanner = new Scanner(new File("input.txt"));
            readAndEvaluate(scanner, out);
        } catch (FileNotFoundException e) {
            RectangleChecker.printAndWrite(out, "Помилка: файл input.txt не знайдено.");
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    /**
     * Зчитує вісім координат зі сканера і виводить результат перевірки.
     *
     * <p>Виконує перевірки:
     * <ul>
     *   <li>достатня кількість цілих чисел у файлі;</li>
     *   <li>всі координати невід'ємні.</li>
     * </ul>
     * </p>
     *
     * @param scanner сканер для читання input.txt
     * @param out     {@link PrintWriter} для output.txt
     */
    private static void readAndEvaluate(Scanner scanner, PrintWriter out) {
        int x1, y1, x2, y2, x3, y3, x4, y4;

        try {
            x1 = readNextCoord(scanner, "P1.x");
            y1 = readNextCoord(scanner, "P1.y");
            x2 = readNextCoord(scanner, "P2.x");
            y2 = readNextCoord(scanner, "P2.y");
            x3 = readNextCoord(scanner, "P3.x");
            y3 = readNextCoord(scanner, "P3.y");
            x4 = readNextCoord(scanner, "P4.x");
            y4 = readNextCoord(scanner, "P4.y");
        } catch (Exception e) {
            RectangleChecker.printAndWrite(out,
                "Помилка читання input.txt: " + e.getMessage());
            return;
        }

        if (!RectangleChecker.areCoordinatesValid(x1, y1, x2, y2, x3, y3, x4, y4)) {
            RectangleChecker.printAndWrite(out,
                "Помилка: input.txt містить від'ємні координати.");
            return;
        }

        String result = RectangleChecker.buildResultLine(
            x1, y1, x2, y2, x3, y3, x4, y4);
        RectangleChecker.printAndWrite(out, result);
    }

    /**
     * Зчитує наступне ціле число зі сканера.
     *
     * <p>Якщо наступний токен не є цілим числом або дані вичерпано —
     * генерує виключення з описовим повідомленням.</p>
     *
     * @param scanner   сканер для читання
     * @param fieldName назва поля (наприклад, "P1.x") для деталізації помилки
     * @return зчитане ціле число
     * @throws Exception якщо дані відсутні або мають некоректний формат
     */
    private static int readNextCoord(Scanner scanner,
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