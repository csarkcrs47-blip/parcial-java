import java.util.Scanner;
import java.util.Arrays;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static int totalAltas = 0;
    static int totalBajas = 0;
    public static void main(String[] args) {
        String[][] celdas1 = new String[5][5];
        String[][] celdas2 = new String[5][5];
        String[][] celdas3 = new String[5][5];
        String[][] celdas4 = new String[5][5];

        inicializarPatio(celdas1);
        inicializarPatio(celdas2);
        inicializarPatio(celdas3);
        inicializarPatio(celdas4);

        while (true) {
            menu();
            int opcion = Integer.parseInt(sc.nextLine());
            limpiarPantalla();
            esperar();
            switch (opcion) {
                case 1:
                    altas(celdas1, celdas2, celdas3, celdas4);
                    break;
                case 2:
                    bajas(celdas1, celdas2, celdas3, celdas4);
                    break;
                case 3:
                    menuBuscar();
                    int opcionBuscar = Integer.parseInt(sc.nextLine());
                    switch (opcionBuscar) {
                        case 1:
                            ubicacionPPL(celdas1);
                            break;
                        case 2:
                            ubicacionPPL(celdas2);
                            break;
                        case 3:
                            ubicacionPPL(celdas3);
                            break;
                        case 4:
                            ubicacionPPL(celdas4);
                            break;

                        default:
                            System.out.println("Opción no válida.");
                            break;
                    }
                    break;
                case 4:
                    System.out.println("¿Qué patio desea imprimir?");
                    menuImprimir();
                    int opcionImprimir = Integer.parseInt(sc.nextLine());
                    limpiarPantalla();
                    esperar();
                    switch (opcionImprimir) {
                        case 1:
                            imprimirMatriz(celdas1);
                            break;
                        case 2:
                            imprimirMatriz(celdas2);
                            break;
                        case 3:
                            imprimirMatriz(celdas3);
                            break;
                        case 4:
                            imprimirMatriz(celdas4);
                            break;
                        default:
                            System.out.println("Opción no válida.");
                    }
                    break;
                case 5:
                    generarReporte(celdas1, celdas2, celdas3, celdas4);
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
        System.out.println("---BIENVENIDO---");
        System.out.println("MENU PRINCIPAL");
        System.out.println("Seleccione una opción:");
        System.out.println("1. ALTAS");
        System.out.println("2. BAJAS");
        System.out.println("3. BUSCAR UBICACION PPL");
        System.out.println("4. IMPRIMIR PATIO");
        System.out.println("5. GENERAR REPORTE");
        System.out.println("6. SALIR");
    }

    public static void menuBuscar() {
        System.out.println("1. Buscar en patio 1");
        System.out.println("2. Buscar en patio 2");
        System.out.println("3. Buscar en patio 3");
        System.out.println("4. Buscar en patio 4");
    }

    public static void menuImprimir() {
        System.out.println("1. Imprimir patio 1");
        System.out.println("2. Imprimir patio 2");
        System.out.println("3. Imprimir patio 3");
        System.out.println("4. Imprimir patio 4");
    }

    public static void imprimirMatriz(String[][] matriz) {
        String[] celdas = { "Celda 1", "Celda 2", "Celda 3", "Celda 4", "Celda 5" };
        String[] pasillos = { "Pasillo 1", "Pasillo 2", "Pasillo 3", "Pasillo 4", "Pasillo 5" };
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

    public static void altas(String[][] celdas1, String[][] celdas2, String[][] celdas3, String[][] celdas4) {
        System.out.print("Ingrese el nombre del PPL: ");
        String PPL = sc.nextLine();
        System.out.print("Situación jurídica (Sindicado/Condenado): ");
        String sJuridica = sc.nextLine();
        System.out.print("Ingrese la edad del PPL: ");
        int edad = Integer.parseInt(sc.nextLine());
        if (edad <= 18) {
            System.out.println("Dee ser mayor a 18 años.");
            return;
        }
        System.out.print("Pertenece a la comunidad LGTBIQ+ : S/N");
        String orientacionSexual = sc.nextLine();
        if (sJuridica.equalsIgnoreCase("Sindicado")) {
            System.out.println("Alta del patio 1");
            asignarCelda(celdas1, PPL);
            totalAltas++;
        } else if (sJuridica.equalsIgnoreCase("Condenado") && edad >= 50) {
            System.out.println("Alta del patio 2");
            asignarCelda(celdas2, PPL);
            totalAltas++;
        } else if (sJuridica.equalsIgnoreCase("Condenado") && orientacionSexual.equalsIgnoreCase("S")) {
            System.out.println("Alta del patio 3");
            asignarCelda(celdas3, PPL);
            totalAltas++;
        } else {
            System.out.println("Alta del patio 4");
            asignarCelda(celdas4, PPL);
            totalAltas++;
        }

    }

    public static void asignarCelda(String[][] celdas, String ppl) {
        for (int i = 0; i < celdas.length; i++) {
            for (int j = 0; j < celdas[i].length; j++) {
                if (celdas[i][j].equals("L")) {
                    celdas[i][j] = ppl;
                    System.out.println("PPL asignado a la celda " + (j + 1) + " del pasillo " + (i + 1));
                    return;
                }
            }
        }
        System.out.println("No hay celdas disponibles.");
    }

    public static void bajas(String[][] celdas1, String[][] celdas2, String[][] celdas3, String[][] celdas4) {
        System.out.print("Ingrese el nombre del PPL a dar de baja: ");
        String nombre = sc.nextLine();
        if (eliminarPPL(nombre, celdas1) || eliminarPPL(nombre, celdas2) || eliminarPPL(nombre, celdas3)
                || eliminarPPL(nombre, celdas4)) {
            System.out.println("PPL dado de baja correctamente.");
            totalBajas++; 
        } else {
            System.out.println("No se encontró el PPL.");
        }
    }

    public static boolean eliminarPPL(String nombre, String[][] celdas) {
        for (int i = 0; i < celdas.length; i++) {
            for (int j = 0; j < celdas[i].length; j++) {
                if (celdas[i][j].equals(nombre)) {
                    celdas[i][j] = "L";
                    return true;
                }
            }
        }
        return false;
    }

    public static void generarReporte(String[][] celdas1, String[][] celdas2, String[][] celdas3, String[][] celdas4) {
        int totalPatio1 = contarPPL(celdas1);
        int totalPatio2 = contarPPL(celdas2);
        int totalPatio3 = contarPPL(celdas3);
        int totalPatio4 = contarPPL(celdas4);

        int totalActual = totalPatio1 + totalPatio2 + totalPatio3 + totalPatio4;

        System.out.println("=====PARTE GENERAL=====");
        System.out.println("Total de PPL: " + totalActual);
        System.out.println("Total altas: " + totalAltas);
        System.out.println("Total bajas: " + totalBajas);
        System.out.println("=====PARTE POR PATIOS=====");
        System.out.println("Total patio 1: " + totalPatio1);
        System.out.println("Total patio 2: " + totalPatio2);
        System.out.println("Total patio 3: " + totalPatio3);
        System.out.println("Total patio 4: " + totalPatio4);
    }

    public static int contarPPL(String[][] patio) {
        int contador = 0;

        for (int i = 0; i < patio.length; i++) {
            for (int j = 0; j < patio[i].length; j++) {
                if (!patio[i][j].equals("L")) {
                    contador++;
                }
            }
        }

        return contador;
    }

    public static void ubicacionPPL(String[][] celdas) {
        System.out.print("Ingrese el nombre del PPL: ");
        String PPL = sc.nextLine();

        for (int i = 0; i < celdas.length; i++) {
            for (int j = 0; j < celdas[i].length; j++) {
                if (celdas[i][j] != null &&
                        celdas[i][j].equalsIgnoreCase(PPL)) {

                    System.out.println(
                            "El PPL " + PPL + " se encuentra en la Celda " + (j + 1) + " del Pasillo " + (i + 1));
                    return;
                }
            }
        }
        System.out.println("El PPL " + PPL + " no se encuentra registrado.");
    }

    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void esperar() {
        System.out.println("Presione Enter para continuar...");
        sc.nextLine();

    }

}
