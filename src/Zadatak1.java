import java.util.Scanner;

public class Zadatak1 {
    public static void main(String[] args) {
        System.out.println("Unesi string:");

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        scanner.close();

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        for (int i = 0; i < input.length(); i++) {
            char znak = input.charAt(i);

            if (Character.isDigit(znak)) {
                brojevi++;
            } else if (Character.isAlphabetic(znak)) {
                slova++;
            } else {
                ostali++;
            }
        }

        System.out.println("Slova " + slova);
        System.out.println("Brojevi " + brojevi);
        System.out.println("Ostali znakovi " + ostali);
    }
}
