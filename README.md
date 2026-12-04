# Sistema de control de productos

Programa de consola escrito en Java para administrar un inventario sencillo. Permite registrar y consultar productos, buscarlos por código, modificar sus datos, agregar existencias y calcular el valor total del inventario.

## Requisitos

- JDK instalado (incluye `javac` y `java`).
- Visual Studio Code con la carpeta del proyecto abierta.

## Estructura

```text
.
├── src/
│   ├── Principal.java
│   └── Producto.java
└── out/
```

`Principal` contiene el menú y las operaciones del programa. `Producto` representa cada producto, valida sus datos y proporciona métodos para calcular el valor del inventario y agregar existencias. Los archivos compilados se guardan en `out`.

## Ejecutar desde Visual Studio Code

1. Abre en Visual Studio Code la carpeta que contiene `src` y `out`.
2. Abre la terminal integrada con **Terminal > Nueva terminal**.
3. En la terminal PowerShell, compila y ejecuta el programa desde la carpeta raíz:

```powershell
javac -encoding UTF-8 -d out src\Producto.java src\Principal.java
java -cp out Principal
```

La primera línea compila las clases y guarda los archivos `.class` en `out`. La segunda inicia el programa en esa misma terminal; escribe el número de una opción del menú y presiona Enter.

En cada inicio se cargan dos productos de ejemplo:

| Código | Nombre | Categoría | Precio | Existencias |
|---:|---|---|---:|---:|
| 101 | Teclado | Accesorios | $350.00 | 5 |
| 102 | Mouse | Accesorios | $180.00 | 10 |

El valor inicial del inventario es de **$3,550.00**. Los cambios se mantienen solo durante la ejecución; no se guardan en archivos ni en una base de datos.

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

El programa valida las entradas numéricas, evita códigos duplicados y rechaza códigos no positivos, textos vacíos, precios negativos y existencias negativas. La cantidad agregada al inventario debe ser mayor que cero.
