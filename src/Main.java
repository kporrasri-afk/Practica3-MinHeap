import java.util.Scanner;

// Interfaz de consola para el montículo mínimo
public class Main {

    private static final Scanner ENTRADA = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("     SIMULADOR DE MONTÍCULO MÍNIMO (SOFT-10)   ");
        System.out.println("==============================================");

        MinHeap heap = new MinHeap();
        menu(heap);

        System.out.println("¡Hasta luego!");
        ENTRADA.close();
    }

    // Menú principal; se repite hasta elegir 0
    private static void menu(MinHeap heap) {
        int opcion;
        do {
            System.out.println();
            System.out.println("-------------------- MENÚ --------------------");
            System.out.println("1. Insertar un valor");
            System.out.println("2. Eliminar el mínimo");
            System.out.println("3. Ver el mínimo (peek)");
            System.out.println("4. Construir montículo desde un arreglo (heapify)");
            System.out.println("5. Mostrar el montículo");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");
            System.out.println();

            switch (opcion) {
                case 1 -> opcionInsertar(heap);
                case 2 -> opcionEliminarMin(heap);
                case 3 -> opcionPeek(heap);
                case 4 -> opcionHeapify(heap);
                case 5 -> opcionMostrar(heap);
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void opcionInsertar(MinHeap heap) {
        int valor = leerEntero("Valor a insertar: ");
        heap.insertar(valor);
        System.out.println("Valor " + valor + " insertado.");
        heap.imprimirArbol();
    }

    private static void opcionEliminarMin(MinHeap heap) {
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Se eliminó el mínimo: " + heap.eliminarMin());
        if (heap.estaVacio()) {
            System.out.println("El montículo quedó vacío.");
        } else {
            heap.imprimirArbol();
        }
    }

    private static void opcionPeek(MinHeap heap) {
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("El mínimo actual es: " + heap.peek());
    }

    // Lee una lista de números separados por espacios o comas y la convierte en montículo
    private static void opcionHeapify(MinHeap heap) {
        int[] arreglo = leerArreglo("Ingrese los números separados por espacios o comas: ");
        if (!heap.estaVacio()) {
            System.out.println("Aviso: el contenido anterior del montículo fue reemplazado.");
        }
        heap.heapify(arreglo);
        System.out.println("Montículo construido:");
        opcionMostrar(heap);
    }

    private static void opcionMostrar(MinHeap heap) {
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Como arreglo (" + heap.getTamano() + " elementos): " + heap);
        System.out.println("Como árbol:");
        heap.imprimirArbol();
    }

    // Repite la pregunta hasta recibir un entero válido
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = ENTRADA.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero válido.");
            }
        }
    }

    // Repite la pregunta hasta recibir al menos un número y que todos sean enteros válidos
    private static int[] leerArreglo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = ENTRADA.nextLine().trim();
            if (linea.isEmpty()) {
                System.out.println("Debe ingresar al menos un número.");
                continue;
            }
            String[] partes = linea.split("[,\\s]+");
            try {
                int[] arreglo = new int[partes.length];
                for (int i = 0; i < partes.length; i++) {
                    arreglo[i] = Integer.parseInt(partes[i]);
                }
                return arreglo;
            } catch (NumberFormatException e) {
                System.out.println("Todos los valores deben ser números enteros.");
            }
        }
    }
}
