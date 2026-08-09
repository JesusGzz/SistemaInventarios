/**
 * Clase abstracta que representa un producto
 * dentro del sistema de inventarios.
 */
public abstract class Producto implements Vendible {

    protected String nombre;
    protected double precio;
    protected int cantidad;

    /**
     * Constructor de Producto.
     */
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    /**
     * Muestra la información básica del producto.
     */
    public void mostrarInfo() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio base: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio final: $" + calcularPrecioFinal());
    }

    /**
     * Cada tipo de producto debe implementar
     * su propia forma de calcular el precio final.
     */
    @Override
    public abstract double calcularPrecioFinal();
}