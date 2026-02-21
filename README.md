# Tienda Virtual en Java

**Autor:** Miguel David Portillo Padilla

## Descripción

Programa en Java que simula una tienda virtual donde los usuarios pueden comprar productos.  
El sistema almacena el catálogo de productos y sus precios en arreglos bidimensionales.

El programa funciona mediante un menú principal que se repite después de ejecutar cada opción, permitiendo que el sistema continúe en ejecución hasta que el usuario seleccione "Salir".

## Estructura de Datos

Los productos se almacenan en una matriz (array bidimensional), donde cada fila representa un producto y contiene:

- Nombre del producto
- Precio

El carrito de compras también gestiona productos seleccionados junto con su cantidad correspondiente.

## Ítems del Menú

1. Mostrar catálogo de productos:  
   Muestra la lista de productos disponibles con sus nombres y precios previamente registrados.

2. Agregar producto al catálogo:  
   Permite ingresar un nuevo producto digitando su nombre y su precio.

3. Agregar productos al carrito:  
   - El usuario selecciona el número del producto en el catálogo y luego indica la cantidad deseada.  
   - El sistema permite agregar múltiples productos preguntando si desea continuar agregando más.  
   - Si la respuesta es negativa, se regresa al menú principal.

4. Ver resumen del carrito:  
   Muestra los productos agregados al carrito con:
    - Nombre del producto
    - Precio unitario
    - Cantidad
    - Subtotal (precio × cantidad)

   Al final se muestra el total general de la compra, calculado como la suma de todos los subtotales.

5. Salir:  
   Finaliza la ejecución del programa.

## Funcionamiento

- El programa inicia mostrando el menú principal.
- Después de ejecutar cualquier opción, el sistema vuelve automáticamente al menú.
- El programa solo termina cuando el usuario selecciona la opción "Salir".