package laboratorioFinal;

public class Producto {

    private int idProducto;
    private String nombre;
    private double precioVenta;
    private Categoria categoria;

    public Producto(int idProducto, String nombre,
            double precioVenta, Categoria categoria) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    @Override
    public String toString() {
        return nombre;
    }
}