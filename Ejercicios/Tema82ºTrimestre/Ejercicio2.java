package Ejercicios.Tema82ºTrimestre;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int prioridad;
        do{
            System.out.println("Prioridad (1 a 3);");
            prioridad = teclado.nextInt();

        } while (prioridad <1 || prioridad >3);
        System.out.println("Prioridad aceptada: " + prioridad);
        teclado.close();
    }
    
}
