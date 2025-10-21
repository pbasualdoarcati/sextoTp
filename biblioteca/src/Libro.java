class Libro {
    private final String isbn;
    private String titulo;
    private String autor;
    private int anio;
    private GeneroLibro genero;
    private int disponibles; 

    public Libro(String isbn, String titulo, String autor, int anio, GeneroLibro genero, int disponibles) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.genero = genero;
        this.disponibles = disponibles;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public GeneroLibro getGenero() {
        return genero;
    }

    public int getDisponibles() {
        return disponibles;
    }

    public void setDisponibles(int n) {
        this.disponibles = n;
    }

    public void setGenero(GeneroLibro g) {
        this.genero = g;
    }

    public void mostrar() {
        System.out.printf("[%s] '%s' - %s (%d) | %s | stock=%d\n",
                isbn, titulo, autor, anio, genero + " - " + genero.getDescripcion(), disponibles);
    }

    @Override
    public String toString() {
        return String.format("Libro{isbn='%s', titulo='%s', autor='%s', anio=%d, genero=%s, disponibles=%d}",
                isbn, titulo, autor, anio, genero, disponibles);
    }
}