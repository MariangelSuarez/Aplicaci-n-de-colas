//Ivan Cruz Chamorro y Mariangel Suarez Herazo
package Cola;

import java.util.Queue;
import java.util.LinkedList;
import javax.swing.*;

public class Libreria {
         public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();

        while (true) {
            String opcion = JOptionPane.showInputDialog(
                "COLA DE IMPRESIÓN\n" +
                "1. Agregar trabajo\n" +
                "2. Imprimir todos (de mayor a menor)\n" +
                "3. Ver cola\n" +
                "4. Salir");

            if (opcion == null || opcion.equals("4")) break;

            switch (opcion) {
                case "1":
                    String nombre = JOptionPane.showInputDialog("Nombre del trabajo:");
                    String tamaño = JOptionPane.showInputDialog("Tamaño (en páginas):");
                    cola.add(nombre + "-" + tamaño);
                    break;

                case "2":
                    if (cola.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay trabajos en la cola.");
                    } else {
                        // Pasar los trabajos a una lista temporal para ordenarlos
                        java.util.List<String> lista = new java.util.ArrayList<>(cola);
                        cola.clear();

                        // Ordenar de mayor a menor tamaño
                        lista.sort((a, b) -> {
                            int ta = Integer.parseInt(a.split("-")[1]);
                            int tb = Integer.parseInt(b.split("-")[1]);
                            return Integer.compare(tb, ta);
                        });

                        // Imprimir en orden
                        StringBuilder sb = new StringBuilder("Orden de impresión:\n");
                        for (String t : lista) {
                            sb.append("Imprimiendo: ").append(t).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, sb.toString());
                    }
                    break;

                case "3":
                    if (cola.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Cola vacía.");
                    } else {
                        StringBuilder ver = new StringBuilder("Trabajos en cola:\n");
                        for (String t : cola) ver.append(t).append("\n");
                        JOptionPane.showMessageDialog(null, ver.toString());
                    }
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }
}

