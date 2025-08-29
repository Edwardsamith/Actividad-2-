import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int baseRectangulo, alturaRectangulo, areaRectangulo;

        System.out.println();
        System.out.println("      Ejercicio 5: Funciones y Métodos         ");
        System.out.println();
        System.out.printf("Ingrese la base de su rectangulo: ");
        baseRectangulo = scanner.nextInt();
        System.out.printf("Ingrese la altura de su rectangulo: ");
        alturaRectangulo = scanner.nextInt();

        areaRectangulo = calcularArea(baseRectangulo, alturaRectangulo);
        System.out.println("El area de su rectangulo es: "+areaRectangulo);

    }

    public static int calcularArea(int base, int altura) {
        int area;
        area = (base * altura);
        return area;
    }
}
