package mx.refacciones.cliente;

import mx.refacciones.componente.ProductoTienda;

/**
 * Cliente: muestra la descripción y el precio sin depender de clases decoradoras.
 */
public class TiendaRefacciones {
    public void mostrarProducto(String titulo, ProductoTienda producto) {
        System.out.println(titulo);
        System.out.println("Descripción: " + producto.obtenerDescripcion());
        System.out.printf("Precio total: $%.2f%n%n", producto.obtenerPrecio());
    }
}
