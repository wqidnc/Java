package Input;

import java.util.Scanner;

public class MiFuncion {

    static Scanner scanner = new Scanner(System.in);

    public static int sumar() {
        System.out.println("---Sumar---");
        System.out.println("Primer numero:");
        int a = scanner.nextInt();

        System.out.println("Segundo numero:");
        int b = scanner.nextInt();
        return a + b;
    }

    public static int restar() {
        System.out.println("---Restar---");
        System.out.println("Primer numero:");
        int a = scanner.nextInt();

        System.out.println("Segundo numero:");
        int b = scanner.nextInt();

        return a - b;
    }

    public static int multiplicar() {
        System.out.println("---Multiplicar---");
        System.out.println("Primer numero:");
        int a = scanner.nextInt();

        System.out.println("Segundo numero:");
        int b = scanner.nextInt();

        return a * b;
    }

    public static int dividir() {
        System.out.println("---Dividir---");
        System.out.println("Primer numero:");
        int a = scanner.nextInt();

        System.out.println("Segundo numero:");
        int b = scanner.nextInt();
        if (a <= 0 || b <= 0){
            System.out.println("No se puede dividir entre cero!");
        }
        return a / b;
    }
}