package org.example.busquedas;

import java.util.Random;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal que demuestra algoritmos de ordenamiento y búsqueda
 * Genera números aleatorios, los ordena y permite buscar elementos
 */
@SpringBootApplication
public class AplicacionBusquedas implements CommandLineRunner {

    private static final int TAMANO_ARREGLO = 20;
    private static final int RANGO_MINIMO = 1;
    private static final int RANGO_MAXIMO = 100;

    public static void main(String[] args) {
        SpringApplication.run(AplicacionBusquedas.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("===========================================");
        System.out.println("  ALGORITMOS DE ORDENAMIENTO Y BÚSQUEDA  ");
        System.out.println("===========================================");

        // Crear instancias de las clases auxiliares
        OrdenamientoInsercion ordenamiento = new OrdenamientoInsercion();
        BusquedaLineal busquedaLineal = new BusquedaLineal();
        BusquedaBinaria busquedaBinaria = new BusquedaBinaria();

        // 1. Generar arreglo de números aleatorios
        int[] arregloOriginal = generarArregloAleatorio(TAMANO_ARREGLO, RANGO_MINIMO, RANGO_MAXIMO);

        // 2. Imprimir el arreglo original
        ordenamiento.imprimirArreglo(arregloOriginal, "ARREGLO ORIGINAL:");

        // 3. Ordenar el arreglo usando algoritmo de inserción
        int[] arregloOrdenado = ordenamiento.ordenar(arregloOriginal);
        ordenamiento.imprimirArreglo(arregloOrdenado, "ARREGLO ORDENADO (Algoritmo de Inserción):");

        // 4. Pedir al usuario un número a buscar
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número que desea buscar (1-100): ");
        int elementoBuscar = scanner.nextInt();

        // 5. Realizar búsqueda lineal en el arreglo original
        BusquedaLineal.ResultadoBusqueda resultadoLineal = busquedaLineal.buscar(arregloOriginal, elementoBuscar);
        mostrarResultadoBusqueda("BÚSQUEDA LINEAL", resultadoLineal);

        // 6. Realizar búsqueda binaria en el arreglo ordenado
        BusquedaLineal.ResultadoBusqueda resultadoBinaria = busquedaBinaria.buscar(arregloOrdenado, elementoBuscar);
        mostrarResultadoBusqueda("BÚSQUEDA BINARIA", resultadoBinaria);

        // 7. Comparar los resultados entre los dos métodos
        compararResultados(resultadoLineal, resultadoBinaria);

        scanner.close();
    }

    private void mostrarResultadoBusqueda(String metodo, BusquedaLineal.ResultadoBusqueda resultado) {
        System.out.println("\n=== " + metodo + " ===");
        if (resultado.isEncontrado()) {
            System.out.println("Elemento encontrado en la posición: " + resultado.getPosicion());
        } else {
            System.out.println("Elemento no encontrado.");
        }
        System.out.println("Comparaciones realizadas: " + resultado.getComparaciones());
    }

    /**
     * Genera un arreglo de números enteros aleatorios
     * @param tamano cantidad de elementos del arreglo
     * @param min valor mínimo (inclusivo)
     * @param max valor máximo (inclusivo)
     * @return arreglo con números aleatorios
     */
    private static int[] generarArregloAleatorio(int tamano, int min, int max) {
        Random random = new Random();
        int[] arreglo = new int[tamano];

        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(max - min + 1) + min;
        }

        return arreglo;
    }

    /**
     * Compara los resultados de la búsqueda lineal y binaria
     * @param resultadoLineal resultado de la búsqueda lineal
     * @param resultadoBinaria resultado de la búsqueda binaria
     */
    private static void compararResultados(BusquedaLineal.ResultadoBusqueda resultadoLineal,
                                           BusquedaLineal.ResultadoBusqueda resultadoBinaria) {
        System.out.println("\n===========================================");
        System.out.println("           COMPARACIÓN DE RESULTADOS      ");
        System.out.println("===========================================");

        // Verificar consistencia de resultados
        if (resultadoLineal.isEncontrado() == resultadoBinaria.isEncontrado()) {
            System.out.println("✓ Ambos métodos dieron el mismo resultado de búsqueda");
        } else {
            System.out.println("✗ INCONSISTENCIA: Los métodos dieron resultados diferentes");
        }

        // Comparar eficiencia
        System.out.println("\nEFICIENCIA DE LOS ALGORITMOS:");
        System.out.println("• Búsqueda Lineal:  " + resultadoLineal.getComparaciones() + " comparaciones");
        System.out.println("• Búsqueda Binaria: " + resultadoBinaria.getComparaciones() + " comparaciones");

        int diferencia = resultadoLineal.getComparaciones() - resultadoBinaria.getComparaciones();
        if (diferencia > 0) {
            System.out.println("• La búsqueda binaria fue " + diferencia + " comparaciones más eficiente");
            System.out.println("• Mejora: " + String.format("%.1f",
                (double) diferencia / resultadoLineal.getComparaciones() * 100) + "% menos comparaciones");
        } else if (diferencia < 0) {
            System.out.println("• La búsqueda lineal fue " + Math.abs(diferencia) + " comparaciones más eficiente");
        } else {
            System.out.println("• Ambos métodos hicieron la misma cantidad de comparaciones");
        }

        // Explicación teórica
        System.out.println("\nANÁLISIS TEÓRICO:");
        System.out.println("• Búsqueda Lineal: O(n) - Puede revisar hasta " + TAMANO_ARREGLO + " elementos");
        System.out.println("• Búsqueda Binaria: O(log n) - Máximo " +
            (int)Math.ceil(Math.log(TAMANO_ARREGLO)/Math.log(2)) + " comparaciones en arreglo ordenado");
    }
}
