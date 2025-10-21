import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Profesor {
    private final String legajo; 
    private String nombre;
    private final List<Curso> cursos = new ArrayList<>();

    public Profesor(String legajo, String nombre) {
        this.legajo = legajo;
        this.nombre = nombre;
    }

    public String getLegajo() {
        return legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Curso> getCursos() {
        return Collections.unmodifiableList(cursos);
    }

    void _agregarCurso(Curso c) {
        if (!cursos.contains(c))
            cursos.add(c);
    }

    void _removerCurso(Curso c) {
        cursos.remove(c);
    }

    @Override
    public String toString() {
        return "Profesor{" + legajo + ", " + nombre + "}";
    }
}