package actividadlistasdoblementeenlazadas;
import java.util.Scanner;

// Camparable para que se pueda comparar
class Nodo<T extends Comparable<T>> {
    T dato;
    Nodo<T> siguiente;
    Nodo<T> anterior;

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}

//  Lista Doble
class ListaDoble<T extends Comparable<T>> {
    private Nodo<T> inicio;
    private Nodo<T> fin;
    private int size;

    public ListaDoble() {
        this.inicio = null;
        this.fin = null;
        this.size = 0;
    }

    public boolean esVacia() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // ✅ Aca mantiene el orden ascendente
    public void insertarOrdenado(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (esVacia()) {
            inicio = fin = nuevoNodo;
        } else if (dato.compareTo(inicio.dato) <= 0) {
            nuevoNodo.siguiente = inicio;
            inicio.anterior = nuevoNodo;
            inicio = nuevoNodo;
        } else if (dato.compareTo(fin.dato) >= 0) {
            fin.siguiente = nuevoNodo;
            nuevoNodo.anterior = fin;
            fin = nuevoNodo;
        } else {
            Nodo<T> actual = inicio;
            while (actual != null && dato.compareTo(actual.dato) > 0) {
                actual = actual.siguiente;
            }
            Nodo<T> anterior = actual.anterior;
            anterior.siguiente = nuevoNodo;
            nuevoNodo.anterior = anterior;
            nuevoNodo.siguiente = actual;
            actual.anterior = nuevoNodo;
        }
        size++;
    }

    
    public boolean eliminar(T dato) {
        if (esVacia()) {
            System.out.println("La lista está vacía");
            return false;
        }

        Nodo<T> actual = inicio;

        // Buscar el nodo con el dato
        while (actual != null && !actual.dato.equals(dato)) {
            actual = actual.siguiente;
        }

        if (actual == null) {
            System.out.println("El valor " + dato + " no se encuentra en la lista.");
            return false;
        }

        // Si se elemina la cabeza
        if (actual == inicio) {
            inicio = inicio.siguiente;
            if (inicio != null) inicio.anterior = null;
            else fin = null; // lista vacía
        }
        // Si se eliminar la cola
        else if (actual == fin) {
            fin = fin.anterior;
            fin.siguiente = null;
        }
        // Si es del medio
        else {
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
        }

        size--;
        System.out.println("Se eliminó el valor " + dato + " correctamente.");
        return true;
    }

    // Mostrar normal
    public void recorrerAdelante() {
        Nodo<T> actual = inicio;
        System.out.print("Recorrido hacia adelante: ");
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

    // Mostrar en reversa
    public void recorrerAtras() {
        Nodo<T> actual = fin;
        System.out.print("Recorrido hacia atrás: ");
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.anterior;
        }
        System.out.println("null");
    }
}

public class Actividadlistasdoblementeenlazadas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaDoble<Integer> listaNumeros = new ListaDoble<>();
        listaNumeros.insertarOrdenado(3);
        listaNumeros.insertarOrdenado(7);
        listaNumeros.insertarOrdenado(9);
        listaNumeros.insertarOrdenado(12);
        listaNumeros.insertarOrdenado(15);
        
        listaNumeros.recorrerAdelante();

        int op;
        do {
            System.out.println("---------------------------------------------");
            System.out.println("¿Qué desea hacer?");
            System.out.println("1) Ingresar un valor");
            System.out.println("2) Eliminar un valor");
            System.out.println("3) Mostrar el inverso de la lista");
            System.out.println("4) Mostrar la lista completa");
            System.out.println("5) Salir");
            System.out.print("Opción: ");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.print("Ingrese el valor a incluir: ");
                    int dato = sc.nextInt();
                    listaNumeros.insertarOrdenado(dato);
                    System.out.println("\nLista actualizada:");
                    listaNumeros.recorrerAdelante();
                    break;

                case 2:
                    System.out.print("Ingrese el valor a eliminar: ");
                    int valor = sc.nextInt();
                    listaNumeros.eliminar(valor);
                    System.out.println("Lista actualizada:");
                    listaNumeros.recorrerAdelante();
                    break;

                case 3:
                    System.out.println("Lista en orden inverso:");
                    listaNumeros.recorrerAtras();
                    break;

                case 4:
                    System.out.println("Lista actual:");
                    listaNumeros.recorrerAdelante();
                    break;

                case 5:
                    sc.close();
                    break;

                default:
                    System.out.println("Opción inválida,ingrese nuevamente");
                    break;
            }

        } while (op != 5);
    }
}
