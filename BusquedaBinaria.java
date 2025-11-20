import java.io.*;
import java.util.*;

public class BusquedaBinaria {

    public static void main(String[] args) {

        List<Integer> lista = new ArrayList<>();
        int numeroBuscado;
        try (BufferedReader br = new BufferedReader(new FileReader("bin.txt"))) {

            // Leer número a buscar
            String linea = br.readLine();
            if (linea == null) {
                System.out.println("ERROR: El archivo está vacío.");
                return;
            }

            numeroBuscado = Integer.parseInt(linea.trim());

            // Leer lista ORDENADA
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (!linea.isEmpty())
                    lista.add(Integer.parseInt(linea));
            }

            if (lista.isEmpty()) {
                System.out.println("ERROR: No hay valores para buscar.");
                return;
            }

        } catch (Exception e) {
            System.out.println("Error al leer bin.txt: " + e.getMessage());
            return;
        }

        int[] arr = lista.stream().mapToInt(i -> i).toArray();

        // ----------------------------
        //   EJECUTAR BÚSQUEDA
        // ----------------------------
        int resultado = busquedaBinariaIterativa(arr, numeroBuscado);
        // int resultado = busquedaBinariaRecursiva(arr, numeroBuscado, 0, arr.length - 1);

        // ----------------------------
        //     ESCRITURA ARCHIVO
        // ----------------------------
        try (PrintWriter pw = new PrintWriter(new FileWriter("salida.txt"))) {
            if (resultado != -1) {
                pw.println("Número encontrado en la posición (índice): " + resultado);
            } else {
                pw.println("El número NO se encontró en la lista.");
            }
        } catch (Exception e) {
            System.out.println("Error al escribir salida.txt: " + e.getMessage());
        }

        System.out.println("Proceso completado. Revisa salida.txt");
    }

    // ----------------------------
    //    BÚSQUEDA BINARIA (ITERATIVA)
    // ----------------------------
    public static int busquedaBinariaIterativa(int[] arr, int objetivo) {
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arr[medio] == objetivo)
                return medio;

            if (arr[medio] < objetivo)
                inicio = medio + 1;
            else
                fin = medio - 1;
        }

        return -1;
    }

    // ----------------------------
    //    BÚSQUEDA BINARIA (RECURSIVA)
    // ----------------------------
    public static int busquedaBinariaRecursiva(int[] arr, int objetivo, int inicio, int fin) {
        if (inicio > fin)
            return -1;

        int medio = (inicio + fin) / 2;

        if (arr[medio] == objetivo)
            return medio;

        if (arr[medio] < objetivo)
            return busquedaBinariaRecursiva(arr, objetivo, medio + 1, fin);

        return busquedaBinariaRecursiva(arr, objetivo, inicio, medio - 1);
    }
}
