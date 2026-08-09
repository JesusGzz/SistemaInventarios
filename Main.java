import java.util.ArrayList;

/**
 * Clase principal del sistema de gestión de inventarios.
 */
public class Main {

    public static void main(String[] args) {

        // Creamos una lista de productos.
        // Aquí se demuestra el polimorfismo.
        ArrayList<Producto> inventario = new ArrayList<>();

        // Agregamos diferentes tipos de productos.
        inventario.add(
            new Electronico("Laptop Lenovo", 15000, 5, 24)
        );

        inventario.add(
            new Alimento("Leche Deslactosada", 35, 20, "12/09/2026")
        );

        inventario.add(
            new Ropa("Sudadera Negra", 650, 10, "XL")
        );

        System.out.println("=================================");
        System.out.println("   SISTEMA DE GESTIÓN DE");
        System.out.println("          INVENTARIOS");
        System.out.println("=================================\n");

        // Recorremos todos los productos.
        // Aunque todos son tratados como Producto,
        // cada objeto ejecuta sus propios métodos.
        for (Producto producto : inventario) {

            producto.mostrarInfo();

            System.out.println();
        }
    }
}