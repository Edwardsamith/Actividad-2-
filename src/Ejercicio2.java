import java.util.Scanner;
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero;

        System.out.println();
        System.out.println("      Ejercicio 2: Estructuras Condicionales (if y switch)       ");
        System.out.println();
        System.out.printf("Ingrese un numero [1-7]:  ");
        numero = scanner.nextInt();

        switch ((numero)) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Es un día laboral.");
                break;
            case 6:
            case 7:
                System.out.println("Es fin de semana.");
                break;
            default:
                System.out.println("Numero ingresado fuera de rango...[1-7].");
        }



    }
}