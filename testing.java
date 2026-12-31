import java.util.Scanner;

public class testing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tu nombre: ");
        String name = scanner.nextLine();
        System.out.print("Tu edad: ");
        int age = scanner.nextInt();
        scanner.close();
    }
}   