public enum GeneroLibro {
    NOVELA("Narrativa de ficción"),
    TECNICO("Contenido técnico / académico"),
    INFANTIL("Lectura para niños"),
    HISTORIA("Ensayos y textos históricos");

    private final String descripcion;

    GeneroLibro(String d) {
        this.descripcion = d;
    }

    public String getDescripcion() {
        return descripcion;
    }
}