package Ejemplos.Tema8;

public class ejemplo5 {
   
    public static void main(String[] args) {
        int pares = 0;                      // contador, empieza en 0
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                pares++;
            }
        }
        System.out.println("Pares: " + pares);
    }
}

