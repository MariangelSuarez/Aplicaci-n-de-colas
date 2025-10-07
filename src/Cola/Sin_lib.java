//Ivan Cruz Chamorro y Mariangel Suarez Herazo
package Cola;

class Trabajo {
    String nombre;
    int tamano;

    public Trabajo(String n, int t) {
        nombre = n;
        tamano = t;
    }
}

class Nodo {
    Trabajo dato;
    Nodo sig;

    public Nodo(Trabajo valor) {
        dato = valor;
        sig = null;
    }
}

class Cola {
    Nodo frente, fin;

    public Cola() {
        frente = fin = null;
    }

    // Agrega un trabajo al final
    public void encolar(String nombre, int tamano) {
        Nodo nuevo = new Nodo(new Trabajo(nombre, tamano));
        if (frente == null) frente = fin = nuevo;
        else { fin.sig = nuevo; fin = nuevo; }
    }

    // Muestra los trabajos en la cola
    public void mostrar() {
        Nodo aux = frente;
        System.out.print("Cola: ");
        while (aux != null) {
            System.out.print(aux.dato.nombre + "(" + aux.dato.tamano + ") ");
            aux = aux.sig;
        }
        System.out.println();
    }

    // Imprime del trabajo más grande al más pequeño
    public void imprimirPorPrioridad() {
        while (frente != null) {
            Nodo mayor = frente, antMayor = null;
            Nodo aux = frente, ant = null;

            // Busca el nodo con mayor tamaño
            while (aux != null) {
                if (aux.dato.tamano > mayor.dato.tamano) {
                    mayor = aux;
                    antMayor = ant;
                }
                ant = aux;
                aux = aux.sig;
            }

            // Elimina el nodo mayor
            if (antMayor == null) frente = mayor.sig;
            else antMayor.sig = mayor.sig;
            if (mayor == fin) fin = antMayor;

            // Simula la impresión
            System.out.println("Imprimiendo: " + mayor.dato.nombre + " (" + mayor.dato.tamano + " pág.)");
        }
    }
}

public class Sin_lib {
    public static void main(String[] args) {
        Cola cola = new Cola();
        cola.encolar("Trabajo1", 5);
        cola.encolar("Trabajo2", 10);
        cola.encolar("Trabajo3", 3);

        cola.mostrar();
        System.out.println("\nImpresión por prioridad:");
        cola.imprimirPorPrioridad();
    }
}