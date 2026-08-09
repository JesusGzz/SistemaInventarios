/**
 * Representa un producto alimenticio.
 */
public class Alimento extends Producto {

    private String fechaCaducidad;

    /**
     * Constructor de Alimento.
     */
    public Alimento(String nombre, double precio,
                    int cantidad, String fechaCaducidad) {

        super(nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * Calcula el precio final agregando 8%.
     */
    @Override
    public double calcularPrecioFinal() {
        return precio * 1.08;
    }

    /**
     * Muestra la información del alimento.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("----------------------------");
    }
}