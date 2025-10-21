class Curso {
    private final String codigo;
    private String nombre;
    private Profesor profesorTitular;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesorTitular() {
        return profesorTitular;
    }

    public void asignarProfesor(Profesor p) {
        if (this.profesorTitular == p)
            return;
        if (this.profesorTitular != null) {
            this.profesorTitular._removerCurso(this);
        }
        this.profesorTitular = p;
        if (p != null)
            p._agregarCurso(this);
    }

    @Override
    public String toString() {
        return String.format("Curso{%s - %s, prof=%s}", codigo, nombre,
                profesorTitular != null ? profesorTitular.getNombre() : "(sin titular)");
    }
}