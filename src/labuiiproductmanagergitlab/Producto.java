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
        
        if (precio < 0) {
            this.precio = 0;
            System.out.println("Precio invalido. Se asigna 0.");
        } else {
            this.precio = precio;
        }
    }

    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
    }

    public double calcularDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
}
