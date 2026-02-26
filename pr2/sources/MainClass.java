import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
		
		int[][] points = new int[4][2];
		
		// Введення координат
        for (int i = 0; i < 4; i++) {

            System.out.println("Точка " + (i + 1));

            // X
            while (true) {
                System.out.print("Введiть X: ");
                int x = scanner.nextInt();

                if (x < 0) {
                    System.out.println("Вiд'ємнi значення забороненi. Спробуйте знову.");
                } else {
                    points[i][0] = x;
                    break;
                }
            }

            // Y
            while (true) {
                System.out.print("Введiть Y: ");
                int y = scanner.nextInt();

                if (y < 0) {
                    System.out.println("Вiд'ємнi значення забороненi. Спробуйте знову.");
                } else {
                    points[i][1] = y;
                    break;
                }
            }
        }

        if (isRectangle(points)) {
            System.out.println("Цi точки утворюють прямокутник.");
        } else {
            System.out.println("Цi точки НЕ утворюють прямокутник.");
        }

        scanner.close();
    }

    // Перевiрка прямокутника
    public static boolean isRectangle(int[][] p) {

        // Обчислюємо квадрати вiдстаней мiж усiма парами точок
        int[] dist = new int[6];
        int index = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                int dx = p[i][0] - p[j][0];
                int dy = p[i][1] - p[j][1];
                dist[index++] = dx * dx + dy * dy;
            }
        }

        java.util.Arrays.sort(dist);

        // Для прямокутника:
        // 4 рiвнi сторони (двi пари однакових)
        // 2 рiвнi дiагоналi
        return dist[0] > 0 &&
               dist[0] == dist[1] &&
               dist[2] == dist[3] &&
               dist[4] == dist[5];
    }
	
}
