import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero, divisores = 0, i;

        System.out.println();
        System.out.println("      Ejercicio 3: Estructuras Repetitivas (for o while)        ");
        System.out.println();
        System.out.printf("Digite su numero a conocer: ");
        numero = scanner.nextInt();
        System.out.printf("Los divisores de "+numero+" son: ");
        for ( i = 1; i <= numero; i++) {
            if (numero % i == 0) {

                System.out.printf(i+", ");
                divisores ++;
            }
        }
        System.out.println("\nEl numero de divisores de " +numero+ " son: "+divisores);
    }
}