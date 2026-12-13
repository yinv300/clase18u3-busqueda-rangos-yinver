import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Producto[] porCodigo = {
            new Producto(101, "Cuaderno", 3.50),
            new Producto(104, "Mochila", 25.00),
            new Producto(108, "Calculadora", 18.00),
            new Producto(112, "Regla", 1.50),
            new Producto(120, "Audifonos", 32.00)
        };

        BuscadorProductos buscadorProd = new BuscadorProductos();
        int idx104 = buscadorProd.buscarPorCodigo(porCodigo, 104);
        int idx999 = buscadorProd.buscarPorCodigo(porCodigo, 999);
        System.out.println("Buscar codigo 104 (Comparable) -> indice=" + idx104 + (idx104 >= 0 ? " | " + porCodigo[idx104] : ""));
        System.out.println("Buscar codigo 999 (no existe) -> indice=" + idx999);

        Producto[] porPrecio = {
            new Producto(112, "Regla", 1.50),
            new Producto(101, "Cuaderno", 3.50),
            new Producto(108, "Calculadora", 18.00),
            new Producto(104, "Mochila", 25.00),
            new Producto(120, "Audifonos", 32.00)
        };

        Comparator<Producto> compPrecio = Comparator.comparingDouble(Producto::getPrecio);
        int idxPrecio = buscadorProd.buscarConComparador(porPrecio, new Producto(0, "", 25.00), compPrecio);
        System.out.println("Buscar precio $25.00 (Comparator) -> indice=" + idxPrecio + (idxPrecio >= 0 ? " | " + porPrecio[idxPrecio] : ""));

        int[] preciosRepetidos = {10, 20, 20, 20, 35, 40, 40, 50};
        BuscadorRangos rangos = new BuscadorRangos();

        System.out.println("Rango 20 -> primera=" + rangos.primeraAparicion(preciosRepetidos, 20)
                + ", ultima=" + rangos.ultimaAparicion(preciosRepetidos, 20)
                + ", total=" + rangos.contarOcurrencias(preciosRepetidos, 20));
        System.out.println("Rango 40 -> primera=" + rangos.primeraAparicion(preciosRepetidos, 40)
                + ", ultima=" + rangos.ultimaAparicion(preciosRepetidos, 40)
                + ", total=" + rangos.contarOcurrencias(preciosRepetidos, 40));
        System.out.println("Rango 25 -> primera=" + rangos.primeraAparicion(preciosRepetidos, 25)
                + ", ultima=" + rangos.ultimaAparicion(preciosRepetidos, 25)
                + ", total=" + rangos.contarOcurrencias(preciosRepetidos, 25));
    }
}
