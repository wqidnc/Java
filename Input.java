import java.util.Scanner;
public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tu nombre: ");
        String name = scanner.nextLine();
        System.out.println("Tu edad: ");
        int age = scanner.nextInt();
        scanner.close();
        System.out.println("Hola ".concat(name) + " tienes " + age + " años");
    }
}
