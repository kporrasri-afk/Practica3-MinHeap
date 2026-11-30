import java.util.ArrayList;

// Montículo mínimo implementado sobre un ArrayList: la casilla 0 es la cima y contiene la clave más pequeña.
public class MinHeap {

    private ArrayList<Integer> monticulo;

    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int getTamano() {
        return monticulo.size();
    }

    // Índices del padre y de los hijos según las fórmulas del montículo
    private int getPadre(int i) {
        return (i - 1) / 2;
    }

    private int getIzquierdo(int i) {
        return (2 * i) + 1;
    }

    private int getDerecho(int i) {
        return (2 * i) + 2;
    }

    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    // Inserta al final del arreglo y sube el nodo hasta su posición correcta
    public void insertar(int nodo) {
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    // Intercambia el nodo con su padre mientras sea menor que él
    private void upHeapify(int i) {
        if (i == 0) {
            return;
        }
        int padre = getPadre(i);
        if (monticulo.get(i) < monticulo.get(padre)) {
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    // Retorna la cima; el último elemento pasa a la cima y se baja hasta su posición correcta.
    // Lanza una excepción si el montículo está vacío.
    public int eliminarMin() {
        if (estaVacio()) {
            throw new IllegalStateException("El montículo está vacío.");
        }
        int minimo = monticulo.getFirst();
        int ultimo = monticulo.removeLast();
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return minimo;
    }

    // Intercambia el nodo con su hijo más pequeño mientras alguno de sus hijos sea menor que él.
    // En caso de empate entre los hijos se elige el izquierdo.
    private void downHeapify(int i) {
        int izquierdo = getIzquierdo(i);
        int derecho = getDerecho(i);
        int menor = i;

        if (izquierdo < monticulo.size() && monticulo.get(izquierdo) < monticulo.get(menor)) {
            menor = izquierdo;
        }
        if (derecho < monticulo.size() && monticulo.get(derecho) < monticulo.get(menor)) {
            menor = derecho;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    // Retorna la cima sin eliminarla. Lanza una excepción si el montículo está vacío.
    public int peek() {
        if (estaVacio()) {
            throw new IllegalStateException("El montículo está vacío.");
        }
        return monticulo.getFirst();
    }

    // Reemplaza el contenido actual por el arreglo recibido, convertido en un montículo válido.
    // Se aplica downHeapify desde el último nodo que tiene hijos hasta la cima.
    public void heapify(int[] arreglo) {
        ArrayList<Integer> nuevo = new ArrayList<>();
        for (int valor : arreglo) {
            nuevo.add(valor);
        }
        monticulo = nuevo;
        for (int i = getPadre(monticulo.size() - 1); i >= 0; i--) {
            downHeapify(i);
        }
    }

    // Representación como arreglo
    @Override
    public String toString() {
        return monticulo.toString();
    }

    // Imprime el montículo con forma de árbol, un nivel por línea
    public void imprimirArbol() {
        int inicio = 0;
        int cantidadNivel = 1;
        int nivel = 0;
        while (inicio < monticulo.size()) {
            int fin = Math.min(inicio + cantidadNivel, monticulo.size());
            System.out.println("  Nivel " + nivel + ": " + monticulo.subList(inicio, fin));
            inicio = fin;
            cantidadNivel *= 2;
            nivel++;
        }
    }
}
