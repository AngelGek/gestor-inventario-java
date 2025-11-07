import java.util.ArrayList; 

public class Inventario {
    private ArrayList<Producto> productos; 

    public Inventario() {
        this.productos = new ArrayList<>(); 
    }

    // Método para añadir un producto nuevo
    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    // Método para buscar un producto por ID
    public Producto buscarProducto(int id) {
        for (Producto p : this.productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null; 
    }

    // Método para listar todos los productos
    public void listarProductos() {
        System.out.println("--- INVENTARIO ACTUAL ---");
        for (Producto p : this.productos) {
            System.out.println("ID: " + p.getId() + " | Nombre: " + p.getNombre() + " | Stock: " + p.getStock());
        }
    }
}