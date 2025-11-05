package src;
public class ListaDoble {
    private int[] datos;       // almacena los valores
    private int[] siguiente;   // almacena el índice del siguiente nodo
    private int[] anterior;    // almacena el índice del nodo anterior
    private int inicio;        // índice del primer elemento
    private int fin;           // índice del último elemento
    private int libre;         // índice del próximo espacio libre
    private int capacidad;     // tamaño máximo de la lista
    private int tamaño;        // cantidad actual de elementos

    // --- Ejercicio 1: Inicialización ---
    public ListaDoble(int capacidad) {
        this.capacidad = capacidad;
        datos = new int[capacidad];
        siguiente = new int[capacidad];
        anterior = new int[capacidad];
        inicio = -1;
        fin = -1;
        libre = 0;
        tamaño = 0;

        // inicializamos todos los punteros como "no conectado"
        for (int i = 0; i < capacidad; i++) {
            siguiente[i] = -1;
            anterior[i] = -1;
        }
    }

    // --- Ejercicio 2: Agregar elemento al final ---
    public void agregar(int valor) {
        if (libre >= capacidad) {
            System.out.println("La lista está llena. No se puede agregar más elementos.");
            return;
        }

        int nuevo = libre;
        datos[nuevo] = valor;
        siguiente[nuevo] = -1; // será el nuevo último
        anterior[nuevo] = fin;

        if (inicio == -1) { // lista vacía
            inicio = nuevo;
        } else {
            siguiente[fin] = nuevo;
        }

        fin = nuevo;
        libre++;
        tamaño++;
    }

    // --- Ejercicio 3: Eliminar por posición ---
    public void eliminar(int posicion) {
        if (posicion < 0 || posicion >= tamaño) {
            System.out.println("Posición inválida.");
            return;
        }

        int actual = inicio;
        for (int i = 0; i < posicion; i++) {
            actual = siguiente[actual];
        }

        int ant = anterior[actual];
        int sig = siguiente[actual];

        // actualizar enlaces
        if (ant != -1) {
            siguiente[ant] = sig;
        } else {
            inicio = sig;
        }

        if (sig != -1) {
            anterior[sig] = ant;
        } else {
            fin = ant;
        }

        // marcar el nodo como libre (opcional)
        anterior[actual] = -1;
        siguiente[actual] = -1;

        tamaño--;
    }

    // --- Ejercicio 4: Mostrar hacia adelante ---
    public void mostrarAdelante() {
        System.out.print("Lista adelante: ");
        int actual = inicio;
        while (actual != -1) {
            System.out.print(datos[actual] + " ");
            actual = siguiente[actual];
        }
        System.out.println();
    }

    // --- Ejercicio 4: Mostrar hacia atrás ---
    public void mostrarAtras() {
        System.out.print("Lista atrás: ");
        int actual = fin;
        while (actual != -1) {
            System.out.print(datos[actual] + " ");
            actual = anterior[actual];
        }
        System.out.println();
    }

    // --- 💡 Desafío adicional: Insertar en posición ---
    public void insertarEnPosicion(int valor, int posicion) {
        if (tamaño >= capacidad) {
            System.out.println("No hay espacio disponible.");
            return;
        }
        if (posicion < 0 || posicion > tamaño) {
            System.out.println("Posición inválida.");
            return;
        }

        int nuevo = libre++;
        datos[nuevo] = valor;
        siguiente[nuevo] = -1;
        anterior[nuevo] = -1;

        if (posicion == 0) {
            // insertar al inicio
            siguiente[nuevo] = inicio;
            if (inicio != -1) anterior[inicio] = nuevo;
            inicio = nuevo;
            if (fin == -1) fin = nuevo;
        } else if (posicion == tamaño) {
            // insertar al final
            anterior[nuevo] = fin;
            if (fin != -1) siguiente[fin] = nuevo;
            fin = nuevo;
        } else {
            // insertar en medio
            int actual = inicio;
            for (int i = 0; i < posicion; i++) {
                actual = siguiente[actual];
            }
            int ant = anterior[actual];
            siguiente[ant] = nuevo;
            anterior[nuevo] = ant;
            siguiente[nuevo] = actual;
            anterior[actual] = nuevo;
        }

        tamaño++;
    }
}
