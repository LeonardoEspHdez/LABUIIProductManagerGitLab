package labuiiproductmanagergitlab;

/**
 *
 * @author Leonardo
 */
public class LABUIIProductManagerGitLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Producto producto = new Producto("Monitor", 3500);
        producto.mostrarInformacion();

        double nuevoPrecio = producto.calcularDescuento(15);
        System.out.println("Precio con 15% de descuento: $" + nuevoPrecio);
    }

}
