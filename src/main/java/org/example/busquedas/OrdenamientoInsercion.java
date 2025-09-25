package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de ordenamiento por inserción
 */
public class OrdenamientoInsercion {

    /**
     * Ordena un arreglo usando el algoritmo de inserción
     * @param arreglo el arreglo a ordenar
     * @return el arreglo ordenado
     */
    public int[] ordenar(int[] arreglo) {
        int[] copia = arreglo.clone();
        for (int i = 1; i < copia.length; i++) {
            int clave = copia[i];
            int j = i - 1;
            while (j >= 0 && copia[j] > clave) {
                copia[j + 1] = copia[j];
                j--;
            }
            copia[j + 1] = clave;
        }
        return copia;
    }

    /**
     * Imprime un arreglo en formato legible
     * @param arreglo el arreglo a imprimir
     * @param mensaje el mensaje a mostrar antes del arreglo
     */
    public void imprimirArreglo(int[] arreglo, String mensaje) {
        System.out.println(mensaje);
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
