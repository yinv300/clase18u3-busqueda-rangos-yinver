public class BuscadorRangos {

    // TODO 3 resuelto: encuentra la primera aparicion.
    public int primeraAparicion(int[] datos, int objetivo) {
        int inicio = 0;
        int fin = datos.length - 1;
        int resultado = -1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (datos[medio] == objetivo) {
                resultado = medio;
                fin = medio - 1;
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return resultado;
    }

    // TODO 4 resuelto: encuentra la ultima aparicion.
    public int ultimaAparicion(int[] datos, int objetivo) {
        int inicio = 0;
        int fin = datos.length - 1;
        int resultado = -1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (datos[medio] == objetivo) {
                resultado = medio;
                inicio = medio + 1;
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return resultado;
    }

    public int contarOcurrencias(int[] datos, int objetivo) {
        int izq = primeraAparicion(datos, objetivo);
        if (izq == -1) {
            return 0;
        }
        int der = ultimaAparicion(datos, objetivo);
        if (der == -1) {
            return 0;
        }
        return der - izq + 1;
    }
}
