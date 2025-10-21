import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Universidad {
    private final String nombre;
    private final List<Profesor> profesores = new ArrayList<>();
    private final List<Curso> cursos = new ArrayList<>();

    public Universidad(String nombre) {
        this.nombre = nombre;
    }

    public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    public void agregarCurso(Curso c) {
        cursos.add(c);
    }

    public Optional<Profesor> buscarProfesor(String legajo) {
        for (Profesor p : profesores)
            if (p.getLegajo().equalsIgnoreCase(legajo))
                return Optional.of(p);
        return Optional.empty();
    }

    public Optional<Curso> buscarCurso(String codigo) {
        for (Curso c : cursos)
            if (c.getCodigo().equalsIgnoreCase(codigo))
                return Optional.of(c);
        return Optional.empty();
    }

    public boolean asignarProfesorACurso(String legajo, String codigo) {
        Optional<Profesor> p = buscarProfesor(legajo);
        Optional<Curso> c = buscarCurso(codigo);
        if (p.isEmpty() || c.isEmpty())
            return false;
        c.get().asignarProfesor(p.get());
        return true;
    }

    public List<Curso> cursosDeProfesor(String legajo) {
        return buscarProfesor(legajo).map(Profesor::getCursos).orElse(List.of());
    }

    public void listarCursos() {
        cursos.forEach(System.out::println);
    }
}