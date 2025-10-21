public class App {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        inv.agregarProducto(new Producto("P001", "Arroz", 1200, 50, CategoriaProducto.ALIMENTOS));
        inv.agregarProducto(new Producto("P002", "TV 43\"", 280000, 8, CategoriaProducto.ELECTRONICA));
        inv.agregarProducto(new Producto("P003", "Remera", 6500, 30, CategoriaProducto.ROPA));
        inv.agregarProducto(new Producto("P004", "Sábana", 12000, 15, CategoriaProducto.HOGAR));
        inv.agregarProducto(new Producto("P005", "Yerba", 3500, 80, CategoriaProducto.ALIMENTOS));

        System.out.println("\n-- Listado completo --");
        inv.listarProductos();

        System.out.println("\n-- Buscar por ID P003 --");
        Producto p = inv.buscarProductoPorId("P003");
        if (p != null)
            p.mostrarInfo();

        System.out.println("\n-- Filtrar por categoría ALIMENTOS --");
        inv.filtrarPorCategoria(CategoriaProducto.ALIMENTOS).forEach(Producto::mostrarInfo);

        System.out.println("\n-- Eliminar P004 y listar --");
        inv.eliminarProducto("P004");
        inv.listarProductos();

        System.out.println("\n-- Actualizar stock P002 a 12 --");
        inv.actualizarStock("P002", 12);
        inv.listarProductos();

        System.out.println("\nTotal stock: " + inv.obtenerTotalStock());

        System.out.println("\nProducto con más stock:");
        System.out.println(inv.obtenerProductoConMayorStock());

        System.out.println("\n-- Precio entre 1000 y 3000 --");
        inv.filtrarProductosPorPrecio(1000, 3000).forEach(Producto::mostrarInfo);

        System.out.println("\n-- Categorías disponibles --");
        inv.mostrarCategoriasDisponibles();
    }
}
