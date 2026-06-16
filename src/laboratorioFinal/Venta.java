package laboratorioFinal;

import java.util.ArrayList;

public class Venta {

    private int idVenta;
    private String fecha;

    private Cliente cliente;
    private Empleado empleado;

    private ArrayList<DetalleVenta> detalles;

    public Venta(int idVenta, String fecha,
            Cliente cliente, Empleado empleado) {

        this.idVenta = idVenta;
        this.fecha = fecha;
        this.cliente = cliente;
        this.empleado = empleado;

        detalles = new ArrayList<>();
    }

    public void agregarDetalle(DetalleVenta detalle) {
        detalles.add(detalle);
    }

    public double calcularTotal() {

        double total = 0;

        for (DetalleVenta d : detalles) {
            total += d.calcularSubtotal();
        }

        return total;
    }

    public void mostrarVenta() {

        System.out.println("VENTA #" + idVenta);
        System.out.println("Fecha: " + fecha);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Empleado: " + empleado.getNombre());

        System.out.println("\nDETALLES:");

        for (DetalleVenta d : detalles) {

            System.out.println(
                    d.getProducto().getNombre()
                    + " Cantidad: "
                    + d.getCantidad()
                    + " Subtotal: $"
                    + d.calcularSubtotal()
            );
        }

        System.out.println("\nTOTAL: $" + calcularTotal());
    }
}