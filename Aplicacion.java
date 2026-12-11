package mx.refacciones;

import mx.refacciones.cliente.TiendaRefacciones;
import mx.refacciones.componente.ProductoTienda;
import mx.refacciones.concreto.RefaccionConcreta;
import mx.refacciones.decorador.EntregaExpres;
import mx.refacciones.decorador.GarantiaExtendida;

public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== Tienda de refacciones para motos ===");
        System.out.println();

        TiendaRefacciones tienda = new TiendaRefacciones();

        // Primera combinación: refacción -> garantía -> entrega.
        ProductoTienda productoConGarantiaYEntrega =
                new EntregaExpres(
                        new GarantiaExtendida(
                                new RefaccionConcreta(
                                        "Cadena de transmisión para moto 125 cc", 750.00
                                )
                        )
                );

        tienda.mostrarProducto("Combinación 1: garantía y entrega",
                productoConGarantiaYEntrega);

        // Segunda combinación: refacción -> entrega -> garantía.
        ProductoTienda productoConEntregaYGarantia =
                new GarantiaExtendida(
                        new EntregaExpres(
                                new RefaccionConcreta(
                                        "Cadena de transmisión para moto 125 cc", 750.00
                                )
                        )
                );

        tienda.mostrarProducto("Combinación 2: entrega y garantía",
                productoConEntregaYGarantia);
    }
}
