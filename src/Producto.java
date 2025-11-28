public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void actualizarPrecio(double nuevoPrecio) throws PrecioInvalidoException {
        if (nuevoPrecio < 0) {
            throw new PrecioInvalidoException("El precio no puede ser negativo" + nuevoPrecio);
        }

        this.precio = nuevoPrecio;
    }
    public double getPrecio () {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }
}
