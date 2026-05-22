package CRUD2;


public interface ModeloAbs {

    // Métodos del CRUD
    void nuevoProducto();
    void consultarProducto();
    void borrarProducto();
    void modificarPrecio();
    void compraProductos();
    void ventaProductos();
    void listadoCompleto();
    void listadoStockMinimo();

    // Métodos de la serialización
    void cargaProductos();
    void salvarProductos();
}