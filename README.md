# Decorator: personalización dinámica de refacciones para motos

## Problema y caso de uso
En la tienda web de refacciones para motocicletas, una refacción puede ofrecerse con servicios adicionales, como una garantía extendida y entrega exprés. La refacción base no debe modificarse para cada servicio ni deben crearse clases distintas para todas las combinaciones posibles.

El patrón Decorator permite envolver el producto con objetos que agregan responsabilidades dinámicamente. En este ejemplo se puede vender una cadena de transmisión sola, con garantía extendida, con entrega exprés o con ambos servicios.

## Patrón aplicado: Decorator
- **Componente (`ProductoTienda`)**: interfaz común que define `obtenerDescripcion()` y `obtenerPrecio()`.
- **Componente concreto (`RefaccionConcreta`)**: representa la refacción original y proporciona su descripción y precio base.
- **Decorador base (`DecoradorProducto`)**: implementa la misma interfaz, conserva una referencia al componente envuelto y delega las operaciones.
- **Decoradores concretos (`GarantiaExtendida` y `EntregaExpres`)**: cada uno envuelve otro `ProductoTienda`, conserva lo que ofrece el objeto interno y agrega su propia descripción y costo.
- **Cliente (`TiendaRefacciones`)**: crea y combina decoradores sin conocer detalles internos de cada envoltura.

## Cómo evita subclases por combinación
Sin Decorator, podrían terminar creándose clases como `CadenaConGarantia`, `CadenaConEntrega`, `CadenaConGarantiaYEntrega`, además de repetir esas variantes para cada refacción. Con Decorator se reutilizan dos envolturas independientes y se combinan en tiempo de ejecución. Las mismas clases decoradoras pueden aplicarse a diferentes productos y el orden de envoltura puede cambiar.

## Orden y resultados observables
El programa crea dos combinaciones:
1. Refacción → Garantía extendida → Entrega exprés.
2. Refacción → Entrega exprés → Garantía extendida.

Ambas incluyen los mismos servicios y el mismo precio total; la descripción muestra el orden de las capas. En este ejemplo los importes son aditivos, por eso el costo no cambia al invertir el orden.

## Cuándo usarlo
Cuando se necesitan agregar características opcionales y combinables a objetos individuales, especialmente si las combinaciones pueden variar durante la ejecución y no conviene modificar la clase original.

## Limitación principal
Muchas capas pueden dificultar el seguimiento del flujo: al llamar un método, la ejecución pasa por varios envoltorios antes de llegar al objeto base. También puede ser más difícil inspeccionar el tipo concreto del objeto y depurar errores cuando existen decoradores anidados.

## Estructura de carpetas
```text
decorator_refacciones_motos/
├── src/main/java/mx/refacciones/
│   ├── Aplicacion.java
│   ├── cliente/TiendaRefacciones.java
│   ├── componente/ProductoTienda.java
│   ├── concreto/RefaccionConcreta.java
│   └── decorador/
│       ├── DecoradorProducto.java
│       ├── GarantiaExtendida.java
│       └── EntregaExpres.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## Requisitos
- JDK 17 o superior.
- No requiere bibliotecas externas ni Maven/Gradle.

Comprueba la instalación:
```bash
java -version
javac -version
```

## Instrucciones para ejecutar

**Linux / macOS**
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out mx.refacciones.Aplicacion
```

**Windows PowerShell**
```powershell
New-Item -ItemType Directory -Force out
$fuentes = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $fuentes
java -cp out mx.refacciones.Aplicacion
```

## Salida esperada
```text
=== Tienda de refacciones para motos ===

Combinación 1: garantía y entrega
Producto: Cadena de transmisión para moto 125 cc
+ Garantía extendida de 12 meses
+ Entrega exprés
Descripción: Cadena de transmisión para moto 125 cc + Garantía extendida de 12 meses + Entrega exprés
Precio total: $980.00

Combinación 2: entrega y garantía
Producto: Cadena de transmisión para moto 125 cc
+ Entrega exprés
+ Garantía extendida de 12 meses
Descripción: Cadena de transmisión para moto 125 cc + Entrega exprés + Garantía extendida de 12 meses
Precio total: $980.00
```

## Validación
1. Compilar y ejecutar con JDK 17 o superior.
2. Verificar que `RefaccionConcreta`, `DecoradorProducto` y los decoradores concretos implementan `ProductoTienda`.
3. Confirmar que cada decorador recibe y envuelve otro `ProductoTienda`.
4. Comparar ambas descripciones: el orden de los servicios cambia.
5. Confirmar que ambos totales son $980.00 y que la refacción original permanece sin modificaciones.
