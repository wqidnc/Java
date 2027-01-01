package Input;
import java.util.Scanner; // se importa scanner
public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tu nombre: ");
        String name = scanner.nextLine(); //aca seria como un imput en python y se declara la variable, en este caso name
        System.out.println("Tu edad: ");
        int age = scanner.nextInt();
        scanner.close(); //aca se cierra el scanner, muy diferente a py
        System.out.println("Hola ".concat(name) + " tienes " + age + " años");
    }
}
