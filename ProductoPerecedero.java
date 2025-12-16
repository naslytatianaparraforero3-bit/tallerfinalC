public class ProductoPerecedero extends Producto {

    public ProductoPerecedero(int id, String nombre, double precio, int cantidadEnStock) {
        super(id, nombre, precio, cantidadEnStock);
    }

    @Override
    public String getCategoria() {
        return "Perecedero";
    }
}
// Lemon