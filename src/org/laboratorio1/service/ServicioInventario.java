package org.laboratorio1.service;
import org.laboratorio1.model.Producto;
import java.util.ArrayList;

public class ServicioInventario {
    private ArrayList<Producto> inventario;
    private final double IVA = 0.13;

    public ServicioInventario() { this.inventario = new ArrayList<>(); }

    public void agregarProducto(Producto producto) { inventario.add(producto); }

    public boolean venderProducto(String sku, int cantidad) {
        for (Producto producto : inventario) {
            if (producto.getSku().equals(sku)) {
                if (producto.getCantidadStock() >= cantidad) {
                    producto.setCantidadStock(producto.getCantidadStock() - cantidad);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public double calcularValorTotalInventario() {
        double subtotal = 0;
        for (Producto producto : inventario) {
            subtotal += producto.getPrecio() * producto.getCantidadStock();
        }
        double iva = subtotal * IVA;
        double total = subtotal + iva;
        
        System.out.println("\n=== DESGLOSE DEL INVENTARIO ===");
        for (Producto producto : inventario) {
            double valorProducto = producto.getPrecio() * producto.getCantidadStock();
            System.out.printf("%s: $%.2f × %d = $%.2f%n", 
                producto.getNombre(), producto.getPrecio(), 
                producto.getCantidadStock(), valorProducto);
        }
        
        System.out.printf("Subtotal sin IVA: $%.2f%n", subtotal);
        System.out.printf("IVA (13%%): $%.2f%n", iva);
        System.out.printf("TOTAL CON IVA: $%.2f%n", total);
        return total;
    }
}
