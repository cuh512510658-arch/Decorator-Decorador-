package mx.refacciones.decorador;

import mx.refacciones.componente.ProductoTienda;

/**
 * Decorador base: mantiene una referencia al componente que está envolviendo.
 */
public abstract class DecoradorProducto implements ProductoTienda {
    protected final ProductoTienda productoEnvuelto;

    protected DecoradorProducto(ProductoTienda productoEnvuelto) {
        if (productoEnvuelto == null) {
            throw new IllegalArgumentException("El producto que se va a envolver no puede ser nulo.");
        }
        this.productoEnvuelto = productoEnvuelto;
    }

    @Override
    public String obtenerDescripcion() {
        return productoEnvuelto.obtenerDescripcion();
    }

    @Override
    public double obtenerPrecio() {
        return productoEnvuelto.obtenerPrecio();
    }
}
