import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] asignaturas = new String[3];
        String[] alumnos = new String[3];
        double[][] calificaciones = new double[3][3];

        System.out.println();
        System.out.println("      Ejercicio 6: Vectores y Matrices          ");
        System.out.println();

        System.out.println("Ingrese los nombres de las asignaturas: ");
        for (int i = 0; i < 3; i++) {
            System.out.print("Asignatura " + (i+1) + ": ");
            asignaturas[i] = sc.nextLine();
        }

        System.out.println("Ingrese los nombres de los alumnos: ");
        for (int j = 0; j < 3; j++) {
            System.out.print("Alumno " + (j+1) + ": ");
            alumnos[j] = sc.nextLine();
        }

        System.out.println("Ingrese las respectivas calificaciones: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Nota de " +alumnos[j]+
                        " en " +asignaturas[i] + ": ");
                calificaciones[i][j] = sc.nextInt();
            }
        }
    }
}
