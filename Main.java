//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;
import java.util.Scanner;

void main() {
    private static char[] ABECEDARIO = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L'};
    private static String[] OPCIONES_MENU = {"Salir", "Reservar", "Butacas libres", "Dos juntas"};
    private static int NUM_FILAS = 4;
    private static int NUM_COLUMNAS = 5;
    private static int NUM_BUTACAS = 0;
    private static char CHAR_LIBRE = 'L';
    private static char CHAR_OCUPADA = '0';

    public static void main(String[] args) {
        char[][] sala = new char[NUM_COLUMNAS][NUM_FILAS];
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);

        crearSala(sala, rd);
        printSala(sala);
        menu(sala, sc);

    }
    public static void crearSala(char[][] sala, Random rd) {
        //VACIAR TODAS
        for(int i=0;i<sala.length;i++) {
            for(int j=0;j<sala[0].length;j++) {
                sala[i][j] = CHAR_LIBRE;
            }
        }

        //AÑADIR LAS OCUPADAS
        int cont = 0;
        while (cont < NUM_BUTACAS) {
            int colum = rd.nextInt(NUM_COLUMNAS);
            int fila = rd.nextInt(NUM_FILAS);

            if (sala[colum][fila] != CHAR_OCUPADA) {
                cont++;
                sala[colum][fila] = CHAR_OCUPADA;
            }
        }
    }
    public static void printSala(char[][] sala) {
        System.out.print("    ");
        for(int i=0;i<sala[0].length;i++) {
            System.out.printf("%d ", i+1);
        }
        for(int i=0;i<sala.length;i++) {
            System.out.printf("\n(%c) ", ABECEDARIO[i]);
            for(int j=0;j<sala[0].length;j++) {
                System.out.printf("%c ", sala[i][j]);
            }
        }
        System.out.println();
    }
    public static void printSalaLibre(char[][] sala) {
        System.out.print("    ");
        for(int i=0;i<sala[0].length;i++) {
            System.out.printf("%d ", i+1);
        }
        for(int i=0;i<sala.length;i++) {
            int cont = 0;
            System.out.printf("\n(%c) ", ABECEDARIO[i]);
            for(int j=0;j<sala[0].length;j++) {
                System.out.printf("%c ", sala[i][j]);
                if (sala[i][j] != CHAR_OCUPADA) cont++;
            }

            System.out.printf(" Butacas libres: %d", cont);
        }
        System.out.println();
    }
    public static void menu(char[][] sala, Scanner sc) {
        System.out.println("Bienvendio al menú del cine");
        for(int i=0;i<OPCIONES_MENU.length;i++) {
            System.out.printf("%d) %s\n", i, OPCIONES_MENU[i]);
        }
        int opcion = 1;
        while (opcion != 0) {
            System.out.print(": ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 0:
                    break;
                case 1:
                    System.out.println("Has elegido \"Reservar\"");
                    reservar(sala, sc);
                    break;
                case 2:
                    butacasLibres(sala);
                    break;
                case 3:
                    boolean encontrado = false;

                    for(int i=0;!encontrado && i<sala.length;i++) {
                        for(int j=1;!encontrado && j<sala.length;j++) {
                            if(sala[i][j-1] == CHAR_OCUPADA && sala[i][j] == CHAR_OCUPADA) {
                                System.out.printf("Se ha encontrado dos butacas juntas en la fila %c, la butaca %d y %d\n", ABECEDARIO[i],i, i+1);
                                encontrado = true;
                            }
                        }
                    }
                    if(!encontrado) {
                        System.out.println("No se ha encontrado");
                    }
                    break;
                default:
                    System.out.println("Elige entra 0 y 3");
            }
        }
    }
    public static void reservar(char[][] sala, Scanner sc) {
        boolean correcto = false;

        while(!correcto) {
            int colum;
            int fila;

            System.out.println("Introduce una posición de butaca (Ej: C4)");
            System.out.print(": ");
            String valor = sc.next();

            if (valor.length() == 2 && valor.toUpperCase().charAt(0) >= 'A' && valor.toUpperCase().charAt(0) <= 'L') {
                int pos = returnPos(valor.toUpperCase().charAt(0));

                if (pos >= 0 && pos < NUM_COLUMNAS) {
                    colum = pos;
                }
                else {
                    System.out.println("El primer carácter no es una letra permitida");
                    colum = -1;
                }
            }
            else {
                System.out.println("El primer carácter no es una letra permitida");
                colum = -1;
            }

            if (valor.charAt(1) > '0' && valor.charAt(1) <= NUM_FILAS+ '0') {
                fila = valor.charAt(1)-'1';
            }
            else {
                System.out.println("El segundo carácter no es un número dentro del rango");
                fila = -1;
            }

            if (fila >= 0 && colum >= 0) {
                if (sala[colum][fila] != CHAR_OCUPADA) {
                    sala[colum][fila] = CHAR_OCUPADA;
                    correcto = true;
                }
                else System.out.println("Esa casilla está ocupada");
            }
        }
    }
    public static int returnPos(char letra) {
        for(int i=0;i<ABECEDARIO.length;i++) {
            if(ABECEDARIO[i] == letra) {
                return i;
            }
        }
        return -1;
    }
    public static void butacasLibres(char[][] sala) {
        printSalaLibre(sala);
    }
}

}
