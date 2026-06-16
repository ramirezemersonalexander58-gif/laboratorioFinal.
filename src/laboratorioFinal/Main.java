package laboratorioFinal;

public class Main {

    public static void main(String[] args) {

        Categoria bebidas =
                new Categoria(1, "Bebidas");

        Producto coca =
                new Producto(1, "Coca Cola", 1.50, bebidas);

        Producto pepsi =
                new Producto(2, "Pepsi", 1.25, bebidas);

        Cliente cliente =
                new Cliente(
                        1,
                        "Juan Perez",
                        "Sonzacate",
                        "7777-7777");

        Empleado empleado =
                new Empleado(
                        1,
                        "Carlos Lopez",
                        "Cajero");

        Venta venta =
                new Venta(
                        1,
                        "15/06/2026",
                        cliente,
                        empleado);

        venta.agregarDetalle(
                new DetalleVenta(2, coca));

        venta.agregarDetalle(
                new DetalleVenta(3, pepsi));

        venta.mostrarVenta();
    }
}