public class MainProducto {
    public static void main(String[] args){
        Producto p = new Producto("Portatil", 1500.99);

        try {
            System.out.println("Precio actual: " + p.getPrecio());
            p.actualizarPrecio(-500);
        } catch (PrecioInvalidoException e) {
            System.out.println("Error al actualizar el precio: " + e.getMessage());
        }

        try {
            p.actualizarPrecio(1200);
            System.out.println("Nuevo precio: " + p.getPrecio());
        } catch (PrecioInvalidoException e) {
            System.out.println("Error al actualizar el precio: " + e.getMessage());
        }
    }
}
