# Sistema de control de productos

Programa de consola escrito en Java para administrar un inventario sencillo. Permite registrar y consultar productos, buscarlos por código, modificar sus datos, agregar existencias y calcular el valor total del inventario.

## Requisitos
- JDK instalado.
- Visual Studio Code con soporte para Java.

## Estructura del proyecto

```text
Control_Productos/
├── src/
│   ├── Principal.java
│   └── Producto.java
└── README.md
```

## Descripción de las clases

- **Principal:** contiene el menú principal y las operaciones del programa.
- **Producto:** representa cada producto, valida sus datos y proporciona métodos para calcular el valor del inventario y agregar existencias.

## Productos de ejemplo

En cada inicio se cargan dos productos:

| Código | Nombre | Categoría | Precio | Existencias |
|---:|---|---|---:|---:|
| 101 | Teclado | Accesorios | $350.00 | 5 |
| 102 | Mouse | Accesorios | $180.00 | 10 |

El valor inicial del inventario es de **$3,550.00**.

Los cambios realizados se mantienen únicamente durante la ejecución del programa; no se guardan en archivos ni en una base de datos.

## Opciones del menú

| Opción | Acción |
|---:|---|
| 1 | Registrar un producto |
| 2 | Consultar todos los productos |
| 3 | Buscar un producto por código |
| 4 | Modificar nombre, categoría, precio y existencias |
| 5 | Agregar existencias |
| 6 | Calcular el valor total del inventario |
| 0 | Salir |

## Validaciones

El programa valida las entradas numéricas, evita códigos duplicados y rechaza códigos no positivos, textos vacíos, precios negativos y existencias negativas. La cantidad agregada al inventario debe ser mayor que cero.

## Ejecución

Para ejecutar el proyecto, abre la carpeta en Visual Studio Code y utiliza las herramientas de ejecución de Java para iniciar la clase `Principal`.
