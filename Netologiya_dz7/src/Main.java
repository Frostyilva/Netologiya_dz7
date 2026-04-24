import java.util.Random;
import java.util.Scanner;

public class Main {
    public static final int ROWS = 8;
    public static final int COLS = 8;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] colors = createColors(ROWS, COLS);
        System.out.println("Вывод оригинальной матрицы");
        printColors(colors);
        int number = 1;
        int[] angles = {90, 180, 270};

        System.out.println();
        System.out.println("На какой угол хотите повернуть матрицу?");
        System.out.println();
        System.out.println("Ваши варианты:");
        for (int angle : angles) {
            System.out.println(number + ". " + angle + " градусов");
        }

        int numAngle = scanner.nextInt() - 1;
        System.out.println();


        int[][] rotatedColors = rotateColors(colors, numAngle);
        System.out.println("Вывод повернутой матрицы");
        printColors(rotatedColors);


    }

    public static int[][] createColors(int ROWS, int COLS) {
        int[][] colors = new int[ROWS][COLS];
        Random random = new Random();

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                colors[i][j] = random.nextInt(256);
            }

        }
        return colors;
    }

    public static void printColors(int[][] colors) {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {

                System.out.format("%4d", colors[i][j]);
            }
            System.out.println();
        }
    }

    public static int[][] rotateColors(int[][]colors, int numAngle) {
        int size = colors.length;

        int[][] rotatedColors = new int[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                switch (numAngle) {
                    case 0:
                        rotatedColors[i][j] = colors[size - 1 - j][i];
                        break;
                    case 1:
                        rotatedColors[i][j] = colors[size - 1 - i][size - 1 - j];
                        break;
                    case 2:
                        rotatedColors[size - 1 - j][i] = colors[i][j];
                        break;
                    default:
                        rotatedColors[i][j] = colors[i][j];

                }
            }
        }
        return rotatedColors;
    }

}