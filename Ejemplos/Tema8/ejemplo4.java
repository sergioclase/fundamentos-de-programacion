package Ejemplos.Tema8;

public class ejemplo4 {
    public static void main(String[] args) {
        int suma = 0;                       // el acumulador se declara FUERA del for
        for (int i = 1; i <= 10; i++) {
            suma += i;                      // suma = suma + i
        }
        System.out.println("La suma es " + suma);
    }
}
    

