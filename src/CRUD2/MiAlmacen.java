package CRUD2;


import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MiAlmacen implements ModeloAbs {

    private static final String FICHERO = "productos.dat";
    Scanner sc = new Scanner(System.in);
    ArrayList<Producto> productos = new ArrayList<>();

    // Constructor: carga los productos del fichero al arrancar
    public MiAlmacen() {
        cargaProductos();
    }
    public static void main(String[] args) {
        MiAlmacen almacen = new MiAlmacen();
        int opcion;
        do {
            almacen.mostrarMenu();
            opcion = almacen.leerOpcion();
            switch (opcion) {
                case 1: almacen.nuevoProducto();     break;
                case 2: almacen.consultarProducto(); break;
                case 3: almacen.borrarProducto();    break;
                case 4: almacen.modificarPrecio();   break;
                case 5: almacen.compraProductos();   break;
                case 6: almacen.ventaProductos();    break;
                case 7: almacen.listadoCompleto();   break;
                case 8: almacen.listadoStockMinimo();break;
                case 9: System.out.println("Programa finalizado."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 9);
    }
    public void cargaProductos() {
        File f = new File(FICHERO);
        if (!f.exists()) {
            System.out.println("No hay fichero de datos. Se empieza desde cero.");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHERO))) {
            productos = (ArrayList<Producto>) ois.readObject();
            System.out.println("Productos cargados correctamente.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar productos: " + e.getMessage());
        }
    }
    public void salvarProductos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHERO))) {
            oos.writeObject(productos);
        } catch (IOException e) {
            System.out.println("Error al guardar productos: " + e.getMessage());
        }
    }
    public void mostrarMenu() {
        System.out.println("\n1. Nuevo producto");
        System.out.println("2. Consulta producto");
        System.out.println("3. Borrar producto");
        System.out.println("4. Modificar precio");
        System.out.println("5. Compra de productos");
        System.out.println("6. Venta de productos");
        System.out.println("7. Listado completo");
        System.out.println("8. Productos con stock inferior al mínimo");
        System.out.println("9. Terminar");
    }
    public int leerOpcion() {
        int opcion = -1;
        try {
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Debe introducir un número.");
        } finally {
            sc.nextLine();
        }
        return opcion;
    }
    public void nuevoProducto() {
        try {
            System.out.print("Código: ");
            int codigo = sc.nextInt();
            sc.nextLine();
            if (buscarProducto(codigo) != null) {
                System.out.println("Ya existe un producto con ese código.");
                return;
            }
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Stock: ");
            int stock = sc.nextInt();
            System.out.print("Stock mínimo: ");
            int stockMin = sc.nextInt();
            float precio = leerPrecio();
            if (stock < 0 || stockMin < 0) {
                System.out.println("Stock inválido.");
                return;
            }
            productos.add(new Producto(codigo, nombre, stock, stockMin, precio));
            salvarProductos(); 
            System.out.println("Producto añadido correctamente.");
        } catch (InputMismatchException e) {
            System.out.println("Error de formato.");
            sc.nextLine();
        }
    }
    public void borrarProducto() {
        System.out.print("Código: ");
        int codigo = sc.nextInt();
        Producto p = buscarProducto(codigo);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.println(p);
        System.out.print("¿Confirmar borrado? (s/n): ");
        sc.nextLine();
        String respuesta = sc.nextLine();
        if (respuesta.equalsIgnoreCase("s")) {
            productos.remove(p);
            salvarProductos(); 
            System.out.println("Producto eliminado.");
        }
    }
    public void modificarPrecio() {
        System.out.print("Código: ");
        int codigo = sc.nextInt();
        Producto p = buscarProducto(codigo);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.println(p);
        p.setPrecio(leerPrecio());
        salvarProductos(); 
        System.out.println("Precio actualizado.");
    }
    public void compraProductos() {
        System.out.print("Código: ");
        int codigo = sc.nextInt();
        Producto p = buscarProducto(codigo);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.print("Cantidad comprada: ");
        int cantidad = sc.nextInt();
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida.");
            return;
        }
        p.setStock(p.getStock() + cantidad);
        salvarProductos();
        System.out.println("Stock actualizado.");
    }
    public void ventaProductos() {
        System.out.print("Código: ");
        int codigo = sc.nextInt();
        Producto p = buscarProducto(codigo);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.print("Cantidad vendida: ");
        int cantidad = sc.nextInt();
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida.");
            return;
        }
        if (cantidad > p.getStock()) {
            System.out.println("No hay suficiente stock.");
            return;
        }
        p.setStock(p.getStock() - cantidad);
        salvarProductos();
        System.out.println("Venta realizada.");
    }
    public void consultarProducto() {
        System.out.print("Código: ");
        int codigo = sc.nextInt();
        Producto p = buscarProducto(codigo);
        if (p != null) System.out.println(p);
        else System.out.println("Producto no encontrado.");
    }
    public void listadoCompleto() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }
        for (Producto p : productos) System.out.println(p);
    }
    public void listadoStockMinimo() {
        boolean encontrado = false;
        for (Producto p : productos) {
            if (p.getStock() < p.getStockMin()) {
                System.out.println(p);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No hay productos con stock bajo.");
    }
    public Producto buscarProducto(int codigo) {
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) return p;
        }
        return null;
    }

    public float leerPrecio() {
        float precio;
        do {
            System.out.print("Precio: ");
            precio = sc.nextFloat();
            if (precio <= 0) System.out.println("El precio debe ser mayor que 0.");
        } while (precio <= 0);
        return precio;
    }
}
