import java.util.Scanner;
import java.nio.channels.Pipe.SourceChannel;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] patio1 = new String[5][5];
        String[][] patio2 = new String[5][5];
        String[][] patio3 = new String[5][5];
        String[][] patio4 = new String[5][5];
        int[][] condena2 = new int[5][5];
        int[][] condena3 = new int[5][5];
        int[][] condena4 = new int[5][5];
        inicializarPatio(patio1);
        inicializarPatio(patio2);
        inicializarPatio(patio3);
        inicializarPatio(patio4);

        int edad = 0;
        int contadorPPL = 0;
        String orientacionSexual = "";
        String PPL = "";
        String Sjuridica = "";
        while (true) {
            menu();
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    altas(patio1, patio2, patio3, patio4, condena2, condena3, condena4);
                    break;
                case 2:
                    bajas(patio1, patio2, patio3, patio4, condena2, condena3, condena4);
                    break;
                case 3:
                    imprimirPatio(patio1, patio2, patio3, patio4);
                    break;

                case 4:
                    int ubicacion = ubicacionPPL(PPL, patio1, patio2, patio3, patio4);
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

    public static void inicializarPatio(String[][] patio) {
        for (int i = 0; i < patio.length; i++) {
            Arrays.fill(patio[i], "L");
        }
    }

    public static void altas(String PPL, String Sjuridica, int edad, String orientacionSexual, String[][] patio1,
            String[][] patio2, String[][] patio3, String[][] patio4, int[][] condena2, int[][] condena3,
            int[][] condena4) {
        int altas = 0;
        System.out.print("Ingrese el nombre del PPL: ");
        PPL = sc.nextLine();
        System.out.print("Ingrese la Situacion juridica: ");
        Sjuridica = sc.nextLine();
        System.out.print("Ingrese la edad del PPL: ");
        edad = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese la orientación sexual del PPL: S/N");
        orientacionSexual = sc.nextLine();
        if (Sjuridica == "Sindicado") {
            System.out.println("Alta del patio 1");
            asignarCelda(patio1, PPL);
        } else if (Sjuridica == "Condenado" && edad >= 50) {
            System.out.println("Alta del patio 2");
            asignarCelda(patio2, PPL);
        } else if (Sjuridica == "Condenado" && orientacionSexual == "S") {
            System.out.println("Alta del patio 3");
            asignarCelda(patio3, PPL);
        } else {
            System.out.println("Alta del patio 4");
            asignarCelda(patio4, PPL);
        }
        altas++;

    }

    public static void asignarCelda(String[][] patio, String ppl) {
        for (int i = 0; i < patio.length; i++) {
            for (int j = 0; j < patio[i].length; j++) {
                if (patio[i][j].equals("L")) {
                    patio[i][j] = ppl;
                    System.out.println("PPL asignado a la celda [" + i + "][" + j + "]");
                }
            }
        }
    }

    public static void bajas(String PPL, String Sjuridica, int edad, String orientacionSexual, String[][] patio1,
            String[][] patio2, String[][] patio3, String[][] patio4, int[][] condena2, int[][] condena3,
            int[][] condena4) {
        int bajas = 0;
        System.out.print("Ingrese el nombre del PPL: ");
        PPL = sc.nextLine();
        System.out.print("Ingrese la Situacion juridica: ");
        Sjuridica = sc.nextLine();
        System.out.print("Ingrese la edad del PPL: ");
        edad = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese la orientación sexual del PPL: S/N");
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

    public static void imprimirMatriz(String[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void generarReporte() {
        System.out.println("Generando reporte...");
    }

    public static void ubicacionPPL(String PPL, String[][] patio1, String[][] patio2, String[][] patio3, String[][] patio4) {
        int ubicacion = ubicacionPPL(PPL, patio1);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        ubicacion = ubicacionPPL(PPL, patio2);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        ubicacion = ubicacionPPL(PPL, patio3);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        ubicacion = ubicacionPPL(PPL, patio4);
        if (ubicacion != -1) {
            System.out.println("El PPL " + PPL + " se encuentra en la posición: " + ubicacion);
            return;
        }
        System.out.println("El PPL " + PPL + " no se encuentra en ningún patio.");
    }
}
