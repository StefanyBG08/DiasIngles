import java.util.Scanner;
public class Numeros {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        System.out.print("numero del 1 al 7: ");
        int numero = scanner.nextInt();

        if (numero == 1) {
            System.out.println("Monday");
        } else if (numero == 2) {
            System.out.println("Tuesday");
        } else if (numero == 3) {
            System.out.println("Wednesday");
        } else if (numero == 4) {
            System.out.println("Thursday");
        } else if (numero == 5) {
            System.out.println("Friday");
        } else if (numero == 6) {
            System.out.println("Saturday");
        } else if (numero == 7) {
            System.out.println("Sunday");
        } else {
            System.out.println("Invalid number. Please enter a number between 1 and 7.");
        }
    }
}