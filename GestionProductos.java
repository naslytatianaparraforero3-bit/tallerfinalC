
import java.util.Scanner;

public class GestionProductos {

    private static ListaProductos lista = new ListaProductos();
    private static Scanner scanner = new Scanner(System.in);

    private static int id;
    private static String nombre;
    private static double precio;
    private static int stock;

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Registrar producto general");
            System.out.println("2. Registrar producto perecedero");
            System.out.println("3. Listar productos");
            System.out.println("4. Buscar producto por ID");
            System.out.println("5. Actualizar producto");
            System.out.println("6. Eliminar producto");
            System.out.println("7. Salir");
            System.out.print("Elige una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    registrarProductoGeneral();
                    break;
                case 2:
                    registrarProductoPerecedero();
                    break;
                case 3:
                    lista.listarProductos();
                    break;
                case 4:
                    buscarProducto();
                    break;
                case 5:
                    actualizarProducto();
                    break;
                case 6:
                    eliminarProducto();
                    break;
                case 7:
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 7);
    }

    private static void datosBasicosProducto() {
        System.out.print("ID: ");
        id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nombre: ");
        nombre = scanner.nextLine();

        System.out.print("Precio: ");
        precio = scanner.nextDouble();

        System.out.print("Cantidad en stock: ");
        stock = scanner.nextInt();
    }

    private static void registrarProductoGeneral() {
        datosBasicosProducto();
        lista.agregarProducto(
                new ProductoGeneral(id, nombre, precio, stock)
        );
        System.out.println("Producto general registrado");
    }

    private static void registrarProductoPerecedero() {
        datosBasicosProducto();
        lista.agregarProducto(
                new ProductoPerecedero(id, nombre, precio, stock)
        );
        System.out.println("Producto perecedero registrado");
    }

    private static void buscarProducto() {
        System.out.print("ID a buscar: ");
        int idBuscado = scanner.nextInt();

        Producto p = lista.buscarProducto(idBuscado);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Producto no encontrado");
        }
    }

    private static void actualizarProducto() {
        System.out.print("ID a actualizar: ");
        int idBuscado = scanner.nextInt();
        scanner.nextLine();

        Producto p = lista.buscarProducto(idBuscado);

        if (p != null) {
            System.out.print("Nuevo nombre: ");
            p.setNombre(scanner.nextLine());

            System.out.print("Nuevo precio: ");
            p.setPrecio(scanner.nextDouble());

            System.out.print("Nueva cantidad en stock: ");
            p.setCantidadEnStock(scanner.nextInt());

            System.out.println("Producto actualizado");
        } else {
            System.out.println("Producto no encontrado");
        }
    }

    private static void eliminarProducto() {
        System.out.print("ID del producto a eliminar: ");
        int idBuscado = scanner.nextInt();
        lista.eliminarProducto(idBuscado);
    }
}

// <3