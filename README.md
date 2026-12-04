# Sistema de control de productos

Programa de consola escrito en Java para administrar un inventario sencillo. Permite registrar y consultar productos, buscarlos por código, modificar sus datos, agregar existencias y calcular el valor total del inventario.

## Requisitos
- JDK instalado (incluye `javac` y `java`).
- Visual Studio Code con la carpeta del proyecto abierta.

## Estructura del proyecto

```text
Control_Productos/
├── src/
│   ├── Principal.java
│   └── Producto.java
└── README.md
```

`Principal` contiene el menú y las operaciones del programa. `Producto` representa cada producto, valida sus datos y proporciona métodos para calcular el valor del inventario y agregar existencias.

## Ejecutar desde Visual Studio Code

1. Descarga el repositorio y abre la carpeta del proyecto en Visual Studio Code.
2. Abre la terminal integrada con **Terminal > Nueva terminal**.
3. Ejecuta los siguientes comandos en PowerShell desde la carpeta principal:

```powershell
mkdir out
javac -encoding UTF-8 -d out src\Producto.java src\Principal.java
java -cp out Principal
```

La primera línea crea la carpeta `out` en tu computadora. La segunda compila las clases Java y guarda los archivos `.class` en dicha carpeta. La tercera ejecuta el programa.

## Productos de ejemplo

En cada inicio se cargan dos productos:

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
