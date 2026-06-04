import java.util.Scanner;
import java.util.Arrays;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[][] celdas1 = new String[5][5];
        String[][] celdas2 = new String[5][5];
        String[][] celdas3 = new String[5][5];
        String[][] celdas4 = new String[5][5];
        int[][] condena2 = new int[5][5];
        int[][] condena3 = new int[5][5];
        int[][] condena4 = new int[5][5];
        inicializarPatio(celdas1);
        inicializarPatio(celdas2);
        inicializarPatio(celdas3);
        inicializarPatio(celdas4);
        
        while (true) {
            menu();
            int opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1:
                    altas(celdas1, celdas2, celdas3, celdas4, condena2, condena3, condena4);
                    break;
                case 2:
                    bajas(celdas1, celdas2, celdas3, celdas4);
                    break;
                case 3:
                    System.out.print("Ingrese el nombre del PPL a buscar: ");
                    String PPL = sc.nextLine();
                     ubicacionPPL(PPL, celdas1, celdas2, celdas3, celdas4);
                    break;
                case 4:
                     imprimirPatio(celdas1,celdas2,celdas3,celdas4);
                    break;
                   
                case 5:
                    generarReporte();
                    break;
                case 6:
                    System.out.println("Saliendo del programa.");
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public static void menu() {
        System.out.println("1. ALTAS");
        System.out.println("2. BAJAS");
        System.out.println("3. BUSCAR UBICACION PPL");
        System.out.println("4. IMPRIMIR PATIO");
        System.out.println("5. GENERAR REPORTE");
        System.out.println("6. SALIR");
    }

    public static void imprimirMatriz(String[][] matriz) {
    String[] celdas = {"Celda 1", "Celda 2", "Celda 3", "Celda 4", "Celda 5"};
    String[] pasillos = {"Pasillo 1", "Pasillo 2", "Pasillo 3", "Pasillo 4", "Pasillo 5"};
    System.out.printf("%-15s", "");
    for (int i = 0; i < matriz.length; i++) {
        System.out.printf("%-15s", celdas[i]);
    }
    System.out.println();
    for (int i = 0; i < matriz.length; i++) {
        System.out.printf("%-15s", pasillos[i]);
        for (int j = 0; j < matriz[i].length; j++) {
            System.out.printf("%-15s", matriz[i][j]);
        }
        System.out.println();
    }
}

  public static void imprimirPatio(String[][] patio1, String[][] patio2, String[][] patio3, String[][] patio4) {
        System.out.println("PATIO 1");
        imprimirMatriz(patio1);
        System.out.println("PATIO 2");
        imprimirMatriz(patio2);
        System.out.println("PATIO 3");
        imprimirMatriz(patio3);
        System.out.println("PATIO 4");
        imprimirMatriz(patio4);
    }

    public static void inicializarPatio(String[][] patio) {
        for (int i = 0; i < patio.length; i++) {
            Arrays.fill(patio[i], "L");
        }
    }

    public static void altas( String[][] celdas1,String[][] celdas2, String[][] celdas3, String[][] celdas4, int[][] condena2, int[][] condena3,
            int[][] condena4,) {
        int altas = 0;

        System.out.print("Ingrese el nombre del PPL: ");
        String PPL = sc.nextLine();
        System.out.print("Ingrese la Situacion juridica: ");
        String Sjuridica = sc.nextLine();
        System.out.print("Ingrese la edad del PPL: ");
        edad = Integer.parseInt(sc.nextLine());
        System.out.print("Pertenece a la comunidad LGTBIQ+ : S/N");
        orientacionSexual = sc.nextLine();
        if (Sjuridica == "Sindicado") {
            System.out.println("Alta del patio 1");
            asignarCelda(celdas1, PPL);
        } else if (Sjuridica == "Condenado" && edad >= 50) {
            System.out.println("Alta del patio 2");
            asignarCelda(celdas2, PPL);
        } else if (Sjuridica == "Condenado" && orientacionSexual == "S") {
            System.out.println("Alta del patio 3");
            asignarCelda(celdas3, PPL);
        } else {
            System.out.println("Alta del patio 4");
            asignarCelda(celdas4, PPL);
        }
        altas++;

    }

    public static void asignarCelda(String[][] celdas, String ppl) {
        for (int i = 0; i < celdas.length; i++) {
            for (int j = 0; j < celdas[i].length; j++) {
                if (celdas[i][j].equals("L")) {
                    celdas[i][j] = ppl;
                    System.out.println("PPL asignado a la celda [" + i + "][" + j + "]");
                }
            }
        }
    }

    public static void bajas(String PPL, String Sjuridica, int edad, String orientacionSexual, String[][] celdas1,
            String[][] celdas2, String[][] celdas3, String[][] celdas4, int[][] condena2, int[][] condena3,
            int[][] condena4) {
        int bajas = 0;
        System.out.print("Ingrese el nombre del PPL: ");
        PPL = sc.nextLine();
        System.out.print("Ingrese la Situacion juridica: ");
        Sjuridica = sc.nextLine();
        System.out.print("Ingrese la edad del PPL: ");
        edad = Integer.parseInt(sc.nextLine());
        System.out.print("Pertenece a la comunidad LGTBIQ+ : S/N");
        orientacionSexual = sc.nextLine();
        if (Sjuridica.equalsIgnoreCase("Sindicado")) {
            System.out.println("Baja del patio 1");
        } else if (Sjuridica.equalsIgnoreCase("Condenado") && edad >= 50) {
            System.out.println("Baja del patio 2");
        } else if (Sjuridica.equalsIgnoreCase("Condenado") && orientacionSexual.equalsIgnoreCase("S")) {
            System.out.println("Baja del patio 3");
        } else {
            System.out.println("Baja del patio 4");
            bajas++;
        }

    }

    public static void imprimirPatio(String[][] patio1, String[][] patio2, String[][] patio3, String[][] patio4) {
        System.out.println("Patio 1:");
        imprimirMatriz(patio1);
        System.out.println("Patio 2:");
        imprimirMatriz(patio2);
        System.out.println("Patio 3:");
        imprimirMatriz(patio3);
        System.out.println("Patio 4:");
        imprimirMatriz(patio4);
    }


    public static void generarReporte() {
        System.out.println("Generando reporte...");
    }

    public static void ubicacionPPL(String PPL, String[][] celdas1, String[][] celdas2, String[][] celdas3,
            String[][] celdas4) {
        int ubicacion = ubicacionPPL(PPL, celdas1);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        ubicacion = ubicacionPPL(PPL, celdas2);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        ubicacion = ubicacionPPL(PPL, celdas3);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        ubicacion = ubicacionPPL(PPL, celdas4);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        System.out.println("El PPL " + PPL + " no se encuentra en ninguna celda.");
    }
}
