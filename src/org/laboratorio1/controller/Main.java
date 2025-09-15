package org.laboratorio1.controller;
import org.laboratorio1.model.Producto;
import org.laboratorio1.service.ServicioInventario;

public class Main {
    public static void main(String[] args) {
        ServicioInventario servicio = new ServicioInventario();

        // Crear productos
        Producto producto1 = new Producto("001", "Laptop Gaming", 1850.99, 8);
        Producto producto2 = new Producto("002", "Mouse Inalámbrico", 45.50, 25);
        Producto producto3 = new Producto("003", "Teclado Mecánico", 120.75, 15);
        Producto producto4 = new Producto("004", "Monitor 24\"", 320.00, 12);

        // Agregar al inventario
        servicio.agregarProducto(producto1);
        servicio.agregarProducto(producto2);
        servicio.agregarProducto(producto3);
        servicio.agregarProducto(producto4);

        System.out.println("=== SIMULACIÓN DE VENTAS ===");
        
        // Simular ventas
        boolean ventaExitosa1 = servicio.venderProducto("001", 2);
        boolean ventaExitosa2 = servicio.venderProducto("002", 5);
        boolean ventaFallida = servicio.venderProducto("001", 10);

        // Resultados
        System.out.println("\n=== RESULTADOS DE VENTAS ===");
        System.out.println("Venta exitosa (2 Laptops Gaming): " + ventaExitosa1);
        System.out.println("Venta exitosa (5 Mouses Inalámbricos): " + ventaExitosa2);
        System.out.println("Venta fallida (10 Laptops Gaming): " + ventaFallida);

        // Calcular total
        System.out.println("\n=== VALOR TOTAL DEL INVENTARIO ===");
        double valorTotal = servicio.calcularValorTotalInventario();
    }
}
