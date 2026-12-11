package mx.refacciones.decorador;

import mx.refacciones.componente.ProductoTienda;

/**
 * Agrega la opción de entrega exprés al producto.
 */
public class EntregaExpres extends DecoradorProducto {
    private static final double COSTO_ENTREGA = 80.00;

    public EntregaExpres(ProductoTienda productoEnvuelto) {
        super(productoEnvuelto);
    }

    @Override
    public String obtenerDescripcion() {
        return productoEnvuelto.obtenerDescripcion() + " + Entrega exprés";
    }

    @Override
    public double obtenerPrecio() {
        return productoEnvuelto.obtenerPrecio() + COSTO_ENTREGA;
    }
}
