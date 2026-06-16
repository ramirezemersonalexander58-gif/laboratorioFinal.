package laboratorioFinal;

public class DetalleVenta {

    private int cantidad;
    private Producto producto;

    public DetalleVenta(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
    }

    public double calcularSubtotal() {
        return cantidad * producto.getPrecioVenta();
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}