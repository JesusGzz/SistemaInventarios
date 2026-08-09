/**
 * Representa una prenda de ropa.
 */
public class Ropa extends Producto {

    private String talla;

    /**
     * Constructor de Ropa.
     */
    public Ropa(String nombre, double precio,
                int cantidad, String talla) {

        super(nombre, precio, cantidad);
        this.talla = talla;
    }

    /**
     * Calcula el precio final aplicando
     * un descuento del 10%.
     */
    @Override
    public double calcularPrecioFinal() {
        return precio * 0.90;
    }

    /**
     * Muestra la información de la ropa.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Talla: " + talla);
        System.out.println("----------------------------");
    }
}