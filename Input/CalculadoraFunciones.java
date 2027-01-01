package Input;
import static Input.MiFuncion.*;
public class CalculadoraFunciones {
    public static void main(String[] args) {
        System.out.println("Ingresa 1 para sumar,2 para restar,3 para multiplicar y 4 para dividir ");
        int respuesta = scanner.nextInt();
        if (respuesta > 4 || respuesta < 1){
            System.out.println("Opcion fuera de rango");
        }switch (respuesta){
            case 1:
            System.out.println(sumar());
            break;
            case 2:
            System.out.println(restar());
            break;
            case 3:
            System.out.println(multiplicar());
            break;
            case 4:
            System.out.println(dividir());
            break;
        }
    }
} 
