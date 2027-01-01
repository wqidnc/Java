package Input;
import java.util.Scanner;
public class InputSuma {
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
        System.out.println("Numero 1: ");
        int num1 = scanner.nextInt();
        System.out.println("Numero 2");
        int num2 = scanner.nextInt();
        int resultado = num1 + num2;
        System.out.println("La suma de " + num1 + " mas " + num2 + " es: "+ resultado); // tremendo teatro para sumar 2 numeros
        scanner.close();
    }
}
