/**
 * Representa un producto electrónico.
 */
public class Electronico extends Producto {

    private int garantiaMeses;

    /**
     * Constructor de Electronico.
     */
    public Electronico(String nombre, double precio,
                       int cantidad, int garantiaMeses) {

        super(nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;
    }

    /**
     * Calcula el precio final agregando 16% de IVA.
     */
    @Override
    public double calcularPrecioFinal() {
        return precio * 1.16;
    }

    /**
     * Muestra la información del producto electrónico.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("----------------------------");
    }
}
