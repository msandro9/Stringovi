import java.util.Scanner;

public class Zadatak2 {
    public static void main(String[] args) {
        System.out.println("Unesi string:");

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        scanner.close();

        String[] rijeci = input.split(" ");
        String[] obrnuteRijeci = new String[rijeci.length];

        for (int i = 0; i <= rijeci.length - 1; i++) {
            obrnuteRijeci[rijeci.length - 1 - i] = rijeci[i];
        }

        System.out.println(String.join(" ", obrnuteRijeci));
    }
}
