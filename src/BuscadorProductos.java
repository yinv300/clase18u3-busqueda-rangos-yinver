import java.util.Comparator;

public class BuscadorProductos {

    // TODO 1 resuelto: busqueda binaria por codigo usando el orden natural.
    public int buscarPorCodigo(Producto[] catalogo, int codigoObjetivo) {
        Producto clave = new Producto(codigoObjetivo, "", 0.0);
        int inicio = 0;
        int fin = catalogo.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int comparacion = catalogo[medio].compareTo(clave);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }

    // TODO 2 resuelto: busqueda binaria con un criterio externo.
    public int buscarConComparador(Producto[] catalogo, Producto clave, Comparator<Producto> comparador) {
        int inicio = 0;
        int fin = catalogo.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int comparacion = comparador.compare(catalogo[medio], clave);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
}
