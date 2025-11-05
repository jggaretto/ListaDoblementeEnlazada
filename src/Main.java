package src;
public class Main {
    public static void main(String[] args) {
        ListaDoble lista = new ListaDoble(10);

        // 1 Agregar elementos
        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);
        lista.agregar(40);
        lista.agregar(50);

        // 2️ Mostrar la lista
        lista.mostrarAdelante();
        lista.mostrarAtras();

        // 3️ Eliminar el elemento del medio (posición 2 = valor 30)
        System.out.println("\n Eliminando elemento en posición 2...");
        lista.eliminar(2);

        // 4️ Mostrar nuevamente
        lista.mostrarAdelante();
        lista.mostrarAtras();

        // 5️ Desafío adicional: insertar en posición
        System.out.println("\n Insertando 99 en posición 2...");
        lista.insertarEnPosicion(99, 2);

        lista.mostrarAdelante();
        lista.mostrarAtras();
    }
}

