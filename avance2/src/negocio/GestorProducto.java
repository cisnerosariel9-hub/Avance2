package negocio;

import modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class GestorProducto {
    private List<Producto> inventario;

    public GestorProducto() {
        this.inventario = new ArrayList<>();
    }

    public void registrarNuevoProducto(String codigo, String nombre, double precio, int stockInicial) {
        Producto nuevo = new Producto(codigo, nombre, precio, stockInicial);
        inventario.add(nuevo);
        System.out.println("Producto '" + nombre + "' registrado en el sistema.");
    }

    public void registrarIngreso(String codigo, int cantidad) {
        for (Producto prod : inventario) {
            if (prod.getCodigo().equals(codigo)) {
                prod.actualizarStock(cantidad); // Suma al stock actual
                System.out.println("Ingreso exitoso: Se añadieron " + cantidad + " unidades a " + prod.getNombre());
                return;
            }
        }
        System.out.println("Error: Producto con código " + codigo + " no encontrado.");
    }

    public void registrarVenta(String codigo, int cantidad) {
        for (Producto prod : inventario) {
            if (prod.getCodigo().equals(codigo)) {
                if (prod.getStock() >= cantidad) {
                    prod.actualizarStock(-cantidad);
                    double totalVenta = prod.getPrecio() * cantidad;
                    System.out.println("Venta exitosa: " + cantidad + " x " + prod.getNombre() + " | Total: $" + totalVenta);
                } else {
                    System.out.println("Error: Stock insuficiente para realizar la venta. Stock actual: " + prod.getStock());
                }
                return;
            }
        }
        System.out.println("Error: Producto con código " + codigo + " no encontrado.");
    }

    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO DE PRODUCTOS ---");
        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
        } else {
            for (Producto prod : inventario) {
                System.out.println("Cód: " + prod.getCodigo() +
                        " | Nombre: " + prod.getNombre() +
                        " | Precio: $" + prod.getPrecio() +
                        " | Stock: " + prod.getStock() + " unidades");
            }
        }
        System.out.println("--------------------------------");
    }
}