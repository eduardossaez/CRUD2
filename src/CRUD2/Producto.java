package CRUD2;


import java.io.Serializable;

public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    private int codigo;
    private String nombre;
    private int stock;
    private int stockMin;
    private float precio;

    public Producto(int codigo, String nombre, int stock, int stockMin, float precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMin = stockMin;
        this.precio = precio;
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public int getStockMin() { return stockMin; }
    public float getPrecio() { return precio; }
    public void setStock(int stock) { this.stock = stock; }
    public void setPrecio(float precio) { this.precio = precio; }

    @Override
    public String toString() {
        return String.format(
            "Código: %d | Nombre: %s | Stock: %d | Stock mínimo: %d | Precio: %.2f €",
            codigo, nombre, stock, stockMin, precio
        );
    }
}
