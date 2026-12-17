package Ejercicios.Tema82ºTrimestre;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Trabajos pendientes: ");
        int pendientes = sc.nextInt();
        while (pendientes > 0 ) {
            pendientes -- ;
            System.out.println("Quedan: " + pendientes);
    }
    sc.close();
    }
}
