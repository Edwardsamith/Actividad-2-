import java.text.DecimalFormat;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nombre;
        short edad, edadDoble;
        float salarioMensual, salarioAnual;

        System.out.println();
        System.out.println("               Ejercicio 1: Variables, Tipos de Datos y Operadores.");
        System.out.println();
        System.out.printf("Ingrese su nombre: ");
        nombre = scanner.nextLine();
        System.out.printf("Introduzca su edad: ");
        edad = scanner.nextShort();
        System.out.printf("Digite su salario mensual: ");
        salarioMensual = scanner.nextInt();
        System.out.println();

        edadDoble = (short) (edad * 2);
        salarioAnual = (salarioMensual * 12);

        DecimalFormat formato = new DecimalFormat("#,###.##");

        System.out.println("Sr " + nombre +
                " Su salario anual es igual a: " + formato.format(salarioAnual) +
                " y el doble de su edad es: " + edadDoble + ".");



    }
}
