import java.util.Scanner;
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero, i = 1, multiplos;

        System.out.println();
        System.out.println("      Ejercicio 4: Estructuras Repetitivas (for o while)        ");
        System.out.println();
        System.out.printf("Digite su numero a calcular: ");
        numero = scanner.nextInt();
        System.out.printf("Los primeros 5 multiplos de "+numero+" son: ");
        while (i <= 5 ) {
            multiplos = numero * i;
            if (i < 5) {
                System.out.printf(multiplos + ", ");
            } else {
                System.out.printf(multiplos + ".");
            }
            i++;
        }
    }
}

