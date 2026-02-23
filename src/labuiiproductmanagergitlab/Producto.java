package labuiiproductmanagergitlab;

/**
 *
 * @author Leonardo
 */
public class Producto {

    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
    }

    public double calcularDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
}
