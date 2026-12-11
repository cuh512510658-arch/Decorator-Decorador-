package mx.refacciones.decorador;

import mx.refacciones.componente.ProductoTienda;

/**
 * Agrega al producto una garantía adicional de 12 meses.
 */
public class GarantiaExtendida extends DecoradorProducto {
    private static final double COSTO_GARANTIA = 150.00;

    public GarantiaExtendida(ProductoTienda productoEnvuelto) {
        super(productoEnvuelto);
    }

    @Override
    public String obtenerDescripcion() {
        return productoEnvuelto.obtenerDescripcion() + " + Garantía extendida de 12 meses";
    }

    @Override
    public double obtenerPrecio() {
        return productoEnvuelto.obtenerPrecio() + COSTO_GARANTIA;
    }
}
