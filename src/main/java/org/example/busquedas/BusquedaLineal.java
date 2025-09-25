package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de búsqueda lineal
 */
public class BusquedaLineal {

    /**
     * Realiza una búsqueda lineal en el arreglo
     * @param arreglo el arreglo donde buscar
     * @param elemento el elemento a buscar
     * @return un objeto ResultadoBusqueda con los detalles de la búsqueda
     */
    public ResultadoBusqueda buscar(int[] arreglo, int elemento) {
        int comparaciones = 0;
        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            if (arreglo[i] == elemento) {
                return new ResultadoBusqueda(true, i, comparaciones);
            }
        }
        return new ResultadoBusqueda(false, -1, comparaciones);
    }

    /**
     * Clase interna para encapsular los resultados de la búsqueda
     */
    public static class ResultadoBusqueda {
        private final boolean encontrado;
        private final int posicion;
        private final int comparaciones;

        public ResultadoBusqueda(boolean encontrado, int posicion, int comparaciones) {
            this.encontrado = encontrado;
            this.posicion = posicion;
            this.comparaciones = comparaciones;
        }

        public boolean isEncontrado() {
            return encontrado;
        }

        public int getPosicion() {
            return posicion;
        }

        public int getComparaciones() {
            return comparaciones;
        }
    }
}
