package reservacine.java;


import java.util.Scanner;

public class ReservaCine {
    public static void main(String[] args) {
        try (Scanner leer = new Scanner(System.in)) {
            int[][] asientos = new int[3][4];
            int fila, columna;
            System.out.print("Ingrese fila (0 a 2): ");
            fila = leer.nextInt();
            System.out.print("Ingrese columna (0 a 3): ");
            columna = leer.nextInt();
            asientos[fila][columna] = 1;
            System.out.println("Estado de la sala:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}