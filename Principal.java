import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal del sistema de control de productos.
 * Contiene el menú y administra los objetos de la clase Producto.
 */
public class Principal {
    private static final ArrayList<Producto> productos = new ArrayList<>();
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        // CREACIÓN DE OBJETOS: se crean dos productos mediante el constructor.
        Producto producto1 = new Producto(101, "Teclado", "Accesorios", 350.00, 5);
        Producto producto2 = new Producto(102, "Mouse", "Accesorios", 180.00, 10);
        productos.add(producto1);
        productos.add(producto2);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    consultarProductos();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    actualizarProducto();
                    break;
                case 5:
                    agregarExistencias();
                    break;
                case 6:
                    calcularInventarioTotal();
                    break;
                case 0:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        teclado.close();
    }

    // MÉTODO: muestra las opciones disponibles al usuario.
    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE CONTROL DE PRODUCTOS =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Consultar todos los productos");
        System.out.println("3. Buscar producto por código");
        System.out.println("4. Modificar datos de un producto");
        System.out.println("5. Agregar existencias");
        System.out.println("6. Calcular valor total del inventario");
        System.out.println("0. Salir");
    }

    // MÉTODO: crea y almacena un objeto Producto a partir de datos ingresados.
    private static void registrarProducto() {
        int codigo = leerEntero("Código: ");
        if (codigo <= 0) {
            System.out.println("El código debe ser mayor que cero.");
            return;
        }
        if (buscarPorCodigo(codigo) != null) {
            System.out.println("Ya existe un producto con ese código.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine().trim();
        System.out.print("Categoría: ");
        String categoria = teclado.nextLine().trim();
        double precio = leerDecimal("Precio: ");
        int existencias = leerEntero("Existencias: ");

        if (nombre.isEmpty() || categoria.isEmpty() || !Double.isFinite(precio)
                || precio < 0 || existencias < 0) {
            System.out.println("Los datos no pueden quedar vacíos ni tener valores negativos.");
            return;
        }

        productos.add(new Producto(codigo, nombre, categoria, precio, existencias));
        System.out.println("Producto registrado correctamente.");
    }

    // MÉTODO: recorre la colección y muestra cada objeto.
    private static void consultarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("\nLISTA DE PRODUCTOS");
        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }

    // MÉTODO: busca un objeto por su código y muestra su información.
    private static void buscarProducto() {
        int codigo = leerEntero("Ingrese el código a buscar: ");
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null) {
            System.out.println("No se encontró ningún producto.");
        } else {
            System.out.println(producto);
        }
    }

    // MÉTODO: modifica atributos mediante setters.
    private static void actualizarProducto() {
        int codigo = leerEntero("Ingrese el código del producto a modificar: ");
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null) {
            System.out.println("No se encontró ningún producto.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        String nombre = teclado.nextLine().trim();
        System.out.print("Nueva categoría: ");
        String categoria = teclado.nextLine().trim();
        double precio = leerDecimal("Nuevo precio: ");
        int existencias = leerEntero("Nuevas existencias: ");

        if (nombre.isEmpty() || categoria.isEmpty() || !Double.isFinite(precio)
                || precio < 0 || existencias < 0) {
            System.out.println("Modificación cancelada: datos inválidos.");
            return;
        }

        producto.setNombre(nombre);
        producto.setCategoria(categoria);
        producto.setPrecio(precio);
        producto.setExistencias(existencias);
        System.out.println("Producto actualizado correctamente.");
    }

    // MÉTODO: utiliza el método agregarExistencias de la clase Producto.
    private static void agregarExistencias() {
        int codigo = leerEntero("Ingrese el código del producto: ");
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null) {
            System.out.println("No se encontró ningún producto.");
            return;
        }

        int cantidad = leerEntero("Cantidad a agregar: ");
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }
        producto.agregarExistencias(cantidad);
        System.out.println("Existencias actualizadas.");
    }

    // MÉTODO: suma el valor calculado por cada objeto.
    private static void calcularInventarioTotal() {
        double total = 0.0;
        for (Producto producto : productos) {
            total += producto.calcularValorInventario();
        }
        System.out.printf("Valor total del inventario: $%.2f%n", total);
    }

    // MÉTODO auxiliar: localiza un producto por código.
    private static Producto buscarPorCodigo(int codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo() == codigo) {
                return producto;
            }
        }
        return null;
    }

    // MÉTODOS auxiliares: reciben y validan números sin detener el programa.
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = teclado.nextInt();
                teclado.nextLine();
                return valor;
            } catch (InputMismatchException error) {
                System.out.println("Error: ingrese un número entero válido.");
                teclado.nextLine();
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = teclado.nextDouble();
                teclado.nextLine();
                return valor;
            } catch (InputMismatchException error) {
                System.out.println("Error: ingrese un número válido.");
                teclado.nextLine();
            }
        }
    }
}
