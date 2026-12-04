/**
 * Mi Programa representa un producto del sistema de control de inventario.
 * Sus atributos son privados para aplicar encapsulamiento.
 */
public class Producto {
    // ATRIBUTOS: almacenan las características individuales de cada producto.
    private int codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int existencias;

    // CONSTRUCTOR: recibe los datos iniciales y crea un producto con ellos.
    public Producto(int codigo, String nombre, String categoria, double precio, int existencias) {
        setCodigo(codigo);
        setNombre(nombre);
        setCategoria(categoria);
        setPrecio(precio);
        setExistencias(existencias);
    }

    // ACCESORES (GETTERS): permiten consultar los atributos privados.
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getExistencias() {
        return existencias;
    }

    // MUTADORES (SETTERS): permiten modificar los datos de forma controlada.
    public void setCodigo(int codigo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("El código debe ser mayor que cero.");
        }
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía.");
        }
        this.categoria = categoria.trim();
    }

    public void setPrecio(double precio) {
        if (!Double.isFinite(precio) || precio < 0) {
            throw new IllegalArgumentException("El precio debe ser un número válido y no negativo.");
        }
        this.precio = precio;
    }

    public void setExistencias(int existencias) {
        if (existencias < 0) {
            throw new IllegalArgumentException("Las existencias no pueden ser negativas.");
        }
        this.existencias = existencias;
    }

    // MÉTODO: calcula el valor económico de todas las existencias del producto.
    public double calcularValorInventario() {
        return precio * existencias;
    }

    // MÉTODO: agrega unidades al inventario.
    public void agregarExistencias(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (cantidad > Integer.MAX_VALUE - existencias) {
            throw new IllegalArgumentException("La cantidad supera el límite de existencias.");
        }
        existencias += cantidad;
    }

    // MÉTODO: representa un producto en texto para mostrarlo en el menú.
    @Override
    public String toString() {
        return "Código: " + codigo
                + " | Nombre: " + nombre
                + " | Categoría: " + categoria
                + " | Precio: $" + String.format("%.2f", precio)
                + " | Existencias: " + existencias;
    }
}
