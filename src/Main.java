import java.util.Scanner;

/**
 * Menú principal - Árbol B+
 * Autor: Michael Ramírez Ced 113150466
 */
public class Main {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        int orden = 0;
        while (orden < 3) {
            System.out.print("Defina el orden del árbol (mínimo 3): ");
            try {
                orden = Integer.parseInt(sn.nextLine());
                if (orden < 3) System.out.println("El orden debe ser al menos 3.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
        }

        ArbolBMas arbol = new ArbolBMas(orden);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ ÁRBOL B+ ===");
            System.out.println("1. Insertar llave y dato");
            System.out.println("2. Buscar por llave");
            System.out.println("3. Eliminar llave");
            System.out.println("4. Recorrer (n elementos desde llave)");
            System.out.println("5. Imprimir estructura del árbol");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = sn.nextLine();
            try {
                int opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1:
                        System.out.print("Llave (int): ");
                        int llave = Integer.parseInt(sn.nextLine());
                        System.out.print("Dato (String): ");
                        String valor = sn.nextLine();
                        arbol.insertar(llave, valor);
                        break;

                    case 2:
                        System.out.print("Llave a buscar: ");
                        int b = Integer.parseInt(sn.nextLine());
                        String dato = arbol.buscarConDato(b);
                        System.out.println(dato != null ? "Encontrado → " + dato : "No encontrado");
                        break;

                    case 3:
                        System.out.print("Llave a eliminar: ");
                        int e = Integer.parseInt(sn.nextLine());
                        arbol.eliminar(e);
                        break;

                    case 4:
                        System.out.print("Llave de inicio: ");
                        int inicio = Integer.parseInt(sn.nextLine());
                        System.out.print("Cantidad de elementos: ");
                        int n = Integer.parseInt(sn.nextLine());
                        arbol.recorrer(inicio, n);
                        break;

                    case 5:
                        arbol.imprimirArbol();
                        break;

                    case 6:
                        salir = true;
                        System.out.println("¡Gracias por usar el Árbol B+!");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        }
        sn.close();
    }
}