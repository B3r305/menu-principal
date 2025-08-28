/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadora.meses.del.descuento.de.un.producto.cálculos.de.geometría;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class CalculadoraMesesDelDescuentoDeUnProductoCálculosDeGeometría {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner sc = new Scanner(System.in);
        boolean continuarMenu = true;

        while (continuarMenu) {
            System.out.println("===== MENÚ PRINCIPAL =====");
            System.out.println("1. Calculadora");
            System.out.println("2. Meses del Año");
            System.out.println("3. Descuento de un Producto");
            System.out.println("4. Cálculos de Geometría");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = leerEntero(sc);

            switch (opcion) {
                case 1:
                    calculadora(sc);
                    break;
                case 2:
                    mesesDelAnio(sc);
                    break;
                case 3:
                    descuentoProducto(sc);
                    break;
                case 4:
                    calculosGeometria(sc);
                    break;
                case 5:
                    continuarMenu = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        System.out.println("¡Programa finalizado!");
        sc.close();
    }

    // Método seguro para leer enteros
    public static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Ingresar un número entero: ");
            sc.nextLine(); // Limpiar buffer
        }
        int num = sc.nextInt();
        sc.nextLine(); // Limpiar salto de línea
        return num;
    }

    // Método seguro para leer doubles
    public static double leerDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Ingresar un número válido: ");
            sc.nextLine(); // Limpiar buffer
        }
        double num = sc.nextDouble();
        sc.nextLine(); // Limpiar salto de línea
        return num;
    }

    public static void calculadora(Scanner sc) {
        boolean continuar = true;
        while (continuar) {
            System.out.print("Ingrese operación (S suma, R resta, P/M multiplicación, D división): ");
            char op = sc.next().charAt(0);
            System.out.print("Ingrese el primer número: ");
            int num1 = leerEntero(sc);
            System.out.print("Ingrese el segundo número: ");
            int num2 = leerEntero(sc);

            switch (Character.toLowerCase(op)) {
                case 's': System.out.println("Resultado: " + (num1 + num2)); break;
                case 'r': System.out.println("Resultado: " + (num1 - num2)); break;
                case 'p':
                case 'm': System.out.println("Resultado: " + (num1 * num2)); break;
                case 'd':
                    if (num2 != 0) System.out.println("Resultado: " + (num1 / (double) num2));
                    else System.out.println("Error: División entre cero.");
                    break;
                default: System.out.println("Operación no válida.");
            }

            System.out.print("¿Desea continuar en calculadora? (si/no): ");
            continuar = sc.next().equalsIgnoreCase("si");
        }
    }

    public static void mesesDelAnio(Scanner sc) {
        boolean continuar = true;
        while (continuar) {
            System.out.print("Ingrese el número del mes (1-12): ");
            int mes = leerEntero(sc);
            System.out.print("Ingrese el año: ");
            int anio = leerEntero(sc);

            String nombreMes;
            int dias = 0;
            switch (mes) {
                case 1: nombreMes = "Enero"; dias = 31; break;
                case 2: nombreMes = "Febrero"; dias = (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) ? 29 : 28; break;
                case 3: nombreMes = "Marzo"; dias = 31; break;
                case 4: nombreMes = "Abril"; dias = 30; break;
                case 5: nombreMes = "Mayo"; dias = 31; break;
                case 6: nombreMes = "Junio"; dias = 30; break;
                case 7: nombreMes = "Julio"; dias = 31; break;
                case 8: nombreMes = "Agosto"; dias = 31; break;
                case 9: nombreMes = "Septiembre"; dias = 30; break;
                case 10: nombreMes = "Octubre"; dias = 31; break;
                case 11: nombreMes = "Noviembre"; dias = 30; break;
                case 12: nombreMes = "Diciembre"; dias = 31; break;
                default: nombreMes = "Mes inválido";
            }

            if (!nombreMes.equals("Mes inválido")) {
                System.out.println(nombreMes + " tiene " + dias + " días.");
            } else {
                System.out.println("Número de mes inválido.");
            }

            System.out.print("¿Desea continuar en meses del año? (si/no): ");
            continuar = sc.next().equalsIgnoreCase("si");
        }
    }

    public static void descuentoProducto(Scanner sc) {
        boolean continuar = true;
        while (continuar) {
            System.out.print("Ingrese el monto de la compra: Q");
            double monto = leerDouble(sc);
            double descuento = 0;
            int rango;

            if (monto < 500) rango = 1;
            else if (monto <= 1000) rango = 2;
            else if (monto <= 7000) rango = 3;
            else if (monto <= 15000) rango = 4;
            else rango = 5;

            switch (rango) {
                case 1: descuento = 0; break;
                case 2: descuento = monto * 0.05; break;
                case 3: descuento = monto * 0.11; break;
                case 4: descuento = monto * 0.18; break;
                case 5: descuento = monto * 0.25; break;
            }

            double total = monto - descuento;
            System.out.println("Descuento: Q" + descuento);
            System.out.println("Precio final: Q" + total);

            System.out.print("¿Desea continuar en descuento de producto? (si/no): ");
            continuar = sc.next().equalsIgnoreCase("si");
        }
    }

    public static void calculosGeometria(Scanner sc) {
        boolean continuar = true;
        while (continuar) {
            System.out.print("Ingrese figura (1-cuadrado, 2-rectangulo, 3-triangulo): ");
            int figura = leerEntero(sc);

            switch (figura) {
                case 1:
                    System.out.print("Ingrese el lado: ");
                    double lado = leerDouble(sc);
                    System.out.println("Área: " + (lado * lado));
                    System.out.println("Perímetro: " + (4 * lado));
                    break;
                case 2:
                    System.out.print("Ingrese la base: ");
                    double base = leerDouble(sc);
                    System.out.print("Ingrese la altura: ");
                    double altura = leerDouble(sc);
                    System.out.println("Área: " + (base * altura));
                    System.out.println("Perímetro: " + (2 * (base + altura)));
                    break;
                case 3:
                    System.out.print("Ingrese la base: ");
                    double baseT = leerDouble(sc);
                    System.out.print("Ingrese la altura: ");
                    double alturaT = leerDouble(sc);
                    System.out.println("Área: " + ((baseT * alturaT) / 2));
                    break;
                default:
                    System.out.println("Figura no válida.");
            }

            System.out.print("¿Desea continuar en cálculos de geometría? (si/no): ");
            continuar = sc.next().equalsIgnoreCase("si");
        }
    }
    
}
