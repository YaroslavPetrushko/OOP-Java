package pr3;

import java.io.PrintWriter;

/**
 * Утилітний клас для перевірки чотирикутника на прямокутник
 * та валідації координат точок.
 *
 * <p>Метод визначення прямокутника базується на властивості:
 * чотирикутник є прямокутником тоді і тільки тоді, коли його діагоналі
 * взаємно перетинаються в одній точці (центральна точка)
 * та рівні між собою за довжиною.</p>
 *
 * <p>Клас не призначений для інстанціювання — всі методи статичні.</p>
 */
public class RectangleChecker {

    /**
     * Приватний конструктор — утилітний клас, не підлягає інстанціюванню.
     */
    private RectangleChecker() {}

    /**
     * Перевіряє, чи утворюють чотири точки прямокутник.
     *
     * <p>Метод перебирає всі три можливі варіанти розбиття чотирьох точок
     * на дві пари діагоналей і для кожного варіанту перевіряє умови
     * прямокутника через центральну точку.</p>
     *
     * <p>Три варіанти пар діагоналей:
     * <ul>
     *   <li>Варіант 1: (P1–P2) та (P3–P4)</li>
     *   <li>Варіант 2: (P1–P3) та (P2–P4)</li>
     *   <li>Варіант 3: (P1–P4) та (P2–P3)</li>
     * </ul>
     * </p>
     *
     * @param x1 X-координата точки 1
     * @param y1 Y-координата точки 1
     * @param x2 X-координата точки 2
     * @param y2 Y-координата точки 2
     * @param x3 X-координата точки 3
     * @param y3 Y-координата точки 3
     * @param x4 X-координата точки 4
     * @param y4 Y-координата точки 4
     * @return {@code true}, якщо точки утворюють прямокутник; {@code false} інакше
     */
    public static boolean isRectangle(int x1, int y1,
                                      int x2, int y2,
                                      int x3, int y3,
                                      int x4, int y4) {
        return checkDiagonalPairing(x1, y1, x2, y2, x3, y3, x4, y4)
            || checkDiagonalPairing(x1, y1, x3, y3, x2, y2, x4, y4)
            || checkDiagonalPairing(x1, y1, x4, y4, x2, y2, x3, y3);
    }

    /**
     * Перевіряє одну пару діагоналей: діагональ A–B та діагональ C–D.
     *
     * <p>Умови прямокутника (через центральну точку):
     * <ol>
     *   <li>Середини обох діагоналей збігаються (ознака паралелограма).</li>
     *   <li>Довжини діагоналей рівні (ознака прямокутника).</li>
     *   <li>Діагоналі ненульові (захист від виродженого випадку).</li>
     * </ol>
     * </p>
     *
     * <p>Для уникнення порівняння дробових чисел середини порівнюються
     * у вигляді подвоєних координат: {@code ax+bx == cx+dx}.</p>
     *
     * @param ax X вершини A (кінець першої діагоналі)
     * @param ay Y вершини A
     * @param bx X вершини B (другий кінець першої діагоналі)
     * @param by Y вершини B
     * @param cx X вершини C (кінець другої діагоналі)
     * @param cy Y вершини C
     * @param dx X вершини D (другий кінець другої діагоналі)
     * @param dy Y вершини D
     * @return {@code true}, якщо ця пара діагоналей описує прямокутник
     */
    private static boolean checkDiagonalPairing(int ax, int ay, int bx, int by,
                                                 int cx, int cy, int dx, int dy) {
        // Умова 1: середини діагоналей збігаються
        // (ax+bx)/2 == (cx+dx)/2  ⟺  ax+bx == cx+dx  (ціле ділення не потрібне)
        if (ax + bx != cx + dx || ay + by != cy + dy) {
            return false;
        }

        // Умова 2: квадрати довжин діагоналей рівні
        int diagABsq = (bx - ax) * (bx - ax) + (by - ay) * (by - ay);
        int diagCDsq = (dx - cx) * (dx - cx) + (dy - cy) * (dy - cy);

        // ПЕРЕВІРКА НА ВІДРІЗОК: Точка А не може збігатися з жодною іншою точкою (C або D)
        boolean pointsAreDistinct = (ax != cx || ay != cy) && (ax != dx || ay != dy);

        // Умова 3: діагоналі ненульові (щоб відкинути вироджені фігури)
        return diagABsq == diagCDsq && diagABsq > 0 &&pointsAreDistinct;
    }

    /**
     * Перевіряє, що всі вісім координат не є від'ємними.
     *
     * @param x1 X точки 1
     * @param y1 Y точки 1
     * @param x2 X точки 2
     * @param y2 Y точки 2
     * @param x3 X точки 3
     * @param y3 Y точки 3
     * @param x4 X точки 4
     * @param y4 Y точки 4
     * @return {@code true}, якщо всі координати ≥ 0
     */
    public static boolean areCoordinatesValid(int x1, int y1,
                                               int x2, int y2,
                                               int x3, int y3,
                                               int x4, int y4) {
        return x1 >= 0 && y1 >= 0
            && x2 >= 0 && y2 >= 0
            && x3 >= 0 && y3 >= 0
            && x4 >= 0 && y4 >= 0;
    }

    /**
     * Формує рядок результату для набору з чотирьох точок.
     *
     * <p>Приклад виводу:
     * <pre>
     * P1(0,0) P2(4,0) P3(4,3) P4(0,3)
     * Точки утворюють прямокутник.
     * </pre>
     * </p>
     *
     * @param x1 X точки 1
     * @param y1 Y точки 1
     * @param x2 X точки 2
     * @param y2 Y точки 2
     * @param x3 X точки 3
     * @param y3 Y точки 3
     * @param x4 X точки 4
     * @param y4 Y точки 4
     * @return форматований рядок з координатами та вердиктом
     */
    public static String buildResultLine(int x1, int y1,
                                          int x2, int y2,
                                          int x3, int y3,
                                          int x4, int y4) {
        String coords = "P1(" + x1 + "," + y1 + ") "
                      + "P2(" + x2 + "," + y2 + ") "
                      + "P3(" + x3 + "," + y3 + ") "
                      + "P4(" + x4 + "," + y4 + ")";

        String verdict = isRectangle(x1, y1, x2, y2, x3, y3, x4, y4)
                       ? "Точки утворюють прямокутник."
                       : "Точки НЕ утворюють прямокутник.";

        return coords + "\n" + verdict;
    }

    /**
     * Виводить рядок одночасно у консоль та у файл через {@link PrintWriter}.
     *
     * @param out     {@link PrintWriter}, пов'язаний з output.txt
     * @param message рядок для виводу
     */
    public static void printAndWrite(PrintWriter out, String message) {
        System.out.println(message);
        out.println(message);
    }
}