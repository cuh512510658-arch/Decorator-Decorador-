# Flujo agéntico y asistencia en el desarrollo

## Objetivo
Registrar el uso de asistencia de IA como apoyo para diseñar, implementar y documentar un ejemplo académico del patrón Decorator en una tienda web de refacciones para motocicletas. La revisión y validación final son responsabilidad del equipo.

## Entradas
- Enunciado y criterios de aceptación del patrón Decorator.
- Proyecto de referencia: tienda web de refacciones para motos.
- Necesidad de agregar servicios opcionales combinables sin modificar la refacción base.
- Entregables solicitados: Java, README, flujo agéntico, UML SVG e infografía PDF.

## Pasos
1. **Análisis:** identificar responsabilidades opcionales que pueda adquirir un producto: garantía extendida y entrega exprés.
2. **Diseño:** definir `ProductoTienda` como interfaz común, `RefaccionConcreta` como componente concreto y una clase decoradora base.
3. **Separación de responsabilidades:** implementar un decorador para garantía y otro para entrega; cada uno delega y agrega descripción y costo.
4. **Combinación:** construir dos objetos con distinto orden de envoltura y comprobar el resultado observable.
5. **Documentación y modelado:** elaborar README, diagramas UML y una infografía del patrón.
6. **Validación humana:** revisar código, paquetes, coherencia de diagramas y salida real mediante compilación y ejecución local.

## Agentes o herramientas utilizadas
- **Asistente de IA:** apoyo para interpretar criterios, proponer diseño, generar borradores de código y documentación.
- **JDK (`javac` y `java`):** compilación y ejecución local.
- **Editor de código y Git:** revisión manual, organización del repositorio y control de versiones por el equipo.

La asistencia automatizada no sustituye la revisión del equipo ni demuestra por sí sola que el código haya sido ejecutado en el entorno del estudiante.

## Archivos generados
- `src/main/java/mx/refacciones/`: código Java del caso de uso.
- `README.md`: explicación del problema, patrón, estructura, requisitos y ejecución.
- `docs/uml/diagrama_clases.svg`: clases y relaciones del patrón.
- `docs/uml/diagrama_secuencia.svg`: interacción al consultar y mostrar un producto decorado.
- `docs/infografia_patron.pdf`: definición, funcionamiento, uso, ventajas y limitaciones.
- `docs/flujo_agentico.md`: este registro.

## Validación humana del flujo de trabajo asistido
Antes de entregar, el equipo debe:
- [ ] Compilar todos los archivos con JDK 17 o superior.
- [ ] Ejecutar `mx.refacciones.Aplicacion`.
- [ ] Confirmar que el componente concreto y los decoradores implementan `ProductoTienda`.
- [ ] Confirmar que cada decorador envuelve otro `ProductoTienda` y delega la operación.
- [ ] Verificar que el orden de los decoradores cambia la descripción.
- [ ] Verificar que ambas combinaciones muestran el costo esperado de $980.00.
- [ ] Confirmar que `RefaccionConcreta` no se modifica al agregar servicios.
- [ ] Abrir los dos SVG y el PDF para revisar legibilidad y consistencia.
- [ ] Adjuntar evidencia real de ejecución o revisión del equipo; no afirmar validaciones que no se hayan realizado.
