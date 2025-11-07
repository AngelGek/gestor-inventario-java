public class Producto {
    private int id;
    private String nombre;
    private int stock;

public Producto(int id,String nombre, int stockInicial) {
    this.id =id;
    this.nombre = nombre;
    this.stock = stockInicial;
}
// obtener datos)
    public int getId() { return this.id; }
    public String getNombre() { return this.nombre; }
    public int getStock() { return this.stock; }

    //  modificar datos
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
        }
    }

    public boolean restarStock(int cantidad) {
        if (cantidad > 0 && this.stock >= cantidad) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }
}
