package Input;
import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingresa 1 para sumar o 2 para restar ");
        int respuesta = scanner.nextInt();
        if (respuesta < 1 || respuesta > 2){
        System.out.println("Respuesta fuera de rango");
        } else if (respuesta == 1){
            System.out.println("Ingresa el numero 1: ");
            int num1Suma = scanner.nextInt();
            System.out.println("Ingresa el numero 2: ");
            int num2Suma = scanner.nextInt();
            int resultado = num1Suma + num2Suma;
            System.out.println("La suma entre " + num1Suma + " mas " + num2Suma + " es " + resultado);
        } else {
            System.out.println("Ingresa el numero 1: ");
            int num1Resta = scanner.nextInt();
            System.out.println("Ingresa el numero 2: ");
            int num2Resta = scanner.nextInt();
            int resultado = num1Resta - num2Resta;
            System.out.println("La resta entre " + num1Resta + " menos " + num2Resta + " es " + resultado);
        scanner.close();
        }
    }
}
