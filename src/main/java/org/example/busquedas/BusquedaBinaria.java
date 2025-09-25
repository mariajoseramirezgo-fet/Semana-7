package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de búsqueda binaria
 */
public class BusquedaBinaria {

    /**
     * Realiza una búsqueda binaria en el arreglo ordenado
     * @param arreglo el arreglo ordenado donde buscar
     * @param elemento el elemento a buscar
     * @return un objeto ResultadoBusqueda con los detalles de la búsqueda
     */
    public BusquedaLineal.ResultadoBusqueda buscar(int[] arreglo, int elemento) {
        int inicio = 0;
        int fin = arreglo.length - 1;
        int comparaciones = 0;

        while (inicio <= fin) {
            comparaciones++;
            int medio = inicio + (fin - inicio) / 2;

            if (arreglo[medio] == elemento) {
                return new BusquedaLineal.ResultadoBusqueda(true, medio, comparaciones);
            } else if (arreglo[medio] < elemento) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return new BusquedaLineal.ResultadoBusqueda(false, -1, comparaciones);
    }
}
