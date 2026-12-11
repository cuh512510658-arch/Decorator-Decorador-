package mx.refacciones.concreto;

import mx.refacciones.componente.ProductoTienda;

/**
 * Componente concreto: refacción original sin servicios adicionales.
 */
public class RefaccionConcreta implements ProductoTienda {
    private final String nombre;
    private final double precio;

    public RefaccionConcreta(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String obtenerDescripcion() {
        return nombre;
    }

    @Override
    public double obtenerPrecio() {
        return precio;
    }
}
