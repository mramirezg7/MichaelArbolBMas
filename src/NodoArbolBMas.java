import java.util.ArrayList;
import java.util.List;

/**
 * Clase Nodo para Árbol B+
 * Michael Ramírez Ced 113150466
 */
public class NodoArbolBMas {

    private boolean esHoja;
    private List<Integer> llaves;
    private List<String> datos;           // Solo se usa en hojas
    private List<NodoArbolBMas> hijos;    // Vacío en hojas
    private NodoArbolBMas siguiente;      // Enlace entre hojas (solo en hojas)

    public NodoArbolBMas(boolean esHoja) {
        this.esHoja = esHoja;
        this.llaves = new ArrayList<>();
        this.datos = esHoja ? new ArrayList<>() : null;
        this.hijos = esHoja ? null : new ArrayList<>();
        this.siguiente = null;
    }

    // MÉTODOS
    /**
     * Inserta una clave y su dato en una hoja.
     */
    public void insertarClave(int llave, String valor) {
        int i = llaves.size() - 1;
        while (i >= 0 && llave < llaves.get(i)) {
            i--;
        }
        llaves.add(i + 1, llave);
        datos.add(i + 1, valor);
    }

    /**
     * Divide el nodo cuando está lleno.
     * Retorna el nuevo nodo hermano derecho.
     */
    public NodoArbolBMas dividir() {
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(this.esHoja);
        int m = llaves.size() / 2;

        if (esHoja) {
            // División de hoja
            nuevoNodo.llaves = new ArrayList<>(llaves.subList(m, llaves.size()));
            nuevoNodo.datos = new ArrayList<>(datos.subList(m, datos.size()));

            llaves = new ArrayList<>(llaves.subList(0, m));
            datos = new ArrayList<>(datos.subList(0, m));

            nuevoNodo.siguiente = this.siguiente;
            this.siguiente = nuevoNodo;
        } else {
            // División de nodo interno
            int llaveSubir = llaves.get(m);
            nuevoNodo.llaves = new ArrayList<>(llaves.subList(m + 1, llaves.size()));
            nuevoNodo.hijos = new ArrayList<>(hijos.subList(m + 1, hijos.size()));

            llaves = new ArrayList<>(llaves.subList(0, m));
            hijos = new ArrayList<>(hijos.subList(0, m + 1));

            // La llave del medio sube al padre (no se guarda en ninguno de los dos nodos)
            nuevoNodo.llaves.add(0, llaveSubir); // se agrega temporalmente para que el padre la use
        }
        return nuevoNodo;
    }
    // ================================================================================

    // Getters y Setters
    public boolean esHoja() { return esHoja; }

    public List<Integer> getLlaves() { return llaves; }

    public List<String> getDatos() { return datos; }

    public List<NodoArbolBMas> getHijos() { return hijos; }

    public NodoArbolBMas getSiguiente() { return siguiente; }

    public void setSiguiente(NodoArbolBMas siguiente) { this.siguiente = siguiente; }
}