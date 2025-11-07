import java.util.Scanner; 
import java.util.InputMismatchException; 

public class Main {

    public static void main(String[] args) {
        
    
        Scanner scanner = new Scanner(System.in); 
        Inventario miInventario = new Inventario(); 

        miInventario.agregarProducto(new Producto(101, "Ceramico Gris 30x30", 100));
        miInventario.agregarProducto(new Producto(102, "Porcelanato Blanco 60x60", 50));
        miInventario.agregarProducto(new Producto(201, "Pegamento Trebol blanco 20kg", 80));

        System.out.println(">>> Sistema de Gestión de Inventario iniciado <<<");

        while (true) {
            
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Listar todos los productos");
            System.out.println("2. Registrar ENTRADA de stock");
            System.out.println("3. Registrar SALIDA de stock");
            System.out.println("4. Salir");
            System.out.print("Por favor, seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();

                if (opcion == 1) {
                    
                    miInventario.listarProductos();

                } else if (opcion == 2) {
                    
                    System.out.print("Ingrese el ID del producto: ");
                    int idEntrada = scanner.nextInt();
                    
                    Producto pEntrada = miInventario.buscarProducto(idEntrada); 
                    
                    if (pEntrada != null) { 
                        System.out.print("Ingrese la cantidad a AGREGAR: ");
                        int cantEntrada = scanner.nextInt();
                        pEntrada.agregarStock(cantEntrada); 
                    } else {
                        System.out.println("Error: Producto con ID " + idEntrada + " no encontrado.");
                    }

                } else if (opcion == 3) {
                    
                    System.out.print("Ingrese el ID del producto: ");
                    int idSalida = scanner.nextInt();

                    Producto pSalida = miInventario.buscarProducto(idSalida); 

                    if (pSalida != null) { 
                        System.out.print("Ingrese la cantidad a RESTAR: ");
                        int cantSalida = scanner.nextInt();
                        pSalida.restarStock(cantSalida); 
                    } else {
                        System.out.println("Error: Producto con ID " + idSalida + " no encontrado.");
                    }

                } else if (opcion == 4) {
            
                    System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                    break; 
                
                } else {
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número. Intente de nuevo.");
                scanner.next(); 
            }
        }
       
        scanner.close(); 
    }
}