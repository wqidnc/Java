package Input;
import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingresa 1 para sumar,2 para restar,3 para multiplicar y 4 para dividir ");
        int respuesta = scanner.nextInt();
        if (respuesta < 1 || respuesta > 4){
        System.out.println("Respuesta fuera de rango");
        } switch (respuesta){
            case 1:                          //seria mas facil haciendolo con un def, lo intentare mas tarde
                System.out.println("Ingresa el numero 1: ");
                int num1Suma = scanner.nextInt();
                System.out.println("Ingresa el numero 2: ");
                int num2Suma = scanner.nextInt();
                int resultadoSuma = num1Suma + num2Suma;
                System.out.println("La suma entre " + num1Suma + " mas " + num2Suma + " es " + resultadoSuma);
            case 2:
                System.out.println("Ingresa el numero 1: ");
                int num1Resta = scanner.nextInt();
                System.out.println("Ingresa el numero 2: ");
                int num2Resta = scanner.nextInt();
                int resultadoResta = num1Resta - num2Resta;
                System.out.println("La resta entre " + num1Resta + " menos " + num2Resta + " es " + resultadoResta);
            case 3:
                System.out.println("Ingresa el numero 1: ");
                int num1Multip = scanner.nextInt();
                System.out.println("Ingresa el numero 2: ");
                int num2Multip = scanner.nextInt();
                int resultadoMultip = num1Multip * num2Multip;
                System.out.println("La Multiplicacion entre " + num1Multip + " x " + num2Multip + " es " + resultadoMultip);
            case 4:
                System.out.println("Ingresa el numero 1: ");
                int num1Div = scanner.nextInt();
                System.out.println("Ingresa el numero 2: ");
                int num2Div = scanner.nextInt();
                if (num1Div == 0 || num2Div == 0){
                    System.out.println("No se puede dividir entre cero");
                    break;
                }
                    int resultadoDiv = num1Div / num2Div;
                    System.out.println("La Division entre " + num1Div + " entre " + num2Div + " es " + resultadoDiv);
        scanner.close();
        }
    }
}
