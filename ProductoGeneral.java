public class ProductoGeneral extends Producto {

    public ProductoGeneral(int id, String nombre, double precio, int cantidadEnStock) {
        super(id, nombre, precio, cantidadEnStock);
    }

    @Override
    public String getCategoria() {
        return "General";
    }
}

// like