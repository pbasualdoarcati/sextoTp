class BibliotecaDemo {
    public static void run() {
        Biblioteca b = new Biblioteca();
        b.agregar(new Libro("978-84-01", "El Aleph", "Jorge L. Borges", 1949, GeneroLibro.NOVELA, 5));
        b.agregar(new Libro("978-84-02", "Clean Code", "Robert C. Martin", 2008, GeneroLibro.TECNICO, 12));
        b.agregar(new Libro("978-84-03", "Historia Breve", "Varios", 2015, GeneroLibro.HISTORIA, 3));
        b.agregar(new Libro("978-84-04", "Cuentos para Dormir", "Anónimo", 2020, GeneroLibro.INFANTIL, 9));

        System.out.println("\n== Biblioteca: Listado inicial ==");
        b.listar();

        System.out.println("\nBuscar ISBN 978-84-02");
        System.out.println(b.buscarPorIsbn("978-84-02"));

        System.out.println("\nFiltrar género TECNICO");
        b.porGenero(GeneroLibro.TECNICO).forEach(Libro::mostrar);

        System.out.println("\nActualizar stock 978-84-03 => 7");
        b.actualizarStock("978-84-03", 7);
        b.listar();

        System.out.println("\nTotal ejemplares: " + b.totalEjemplares());
        System.out.println("Libro con mayor stock: " + b.mayorStock());

        System.out.println("\nPor autor contiene 'martin':");
        b.porAutor("martin").forEach(Libro::mostrar);

        System.out.println("\nOrdenados por título:");
        b.ordenadosPorTitulo().forEach(Libro::mostrar);

        System.out.println("\nEliminar 978-84-01 y listar:");
        b.eliminar("978-84-01");
        b.listar();
    }
}