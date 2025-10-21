import java.util.List;

class UniversidadDemo {
    public static void run() {
        Universidad u = new Universidad("UTN");
        Profesor p1 = new Profesor("P-101", "Ada Lovelace");
        Profesor p2 = new Profesor("P-102", "Edsger Dijkstra");
        u.agregarProfesor(p1);
        u.agregarProfesor(p2);

        Curso c1 = new Curso("75.01", "Algoritmos");
        Curso c2 = new Curso("75.15", "Bases de Datos");
        Curso c3 = new Curso("75.20", "Sistemas Operativos");
        u.agregarCurso(c1);
        u.agregarCurso(c2);
        u.agregarCurso(c3);

        u.asignarProfesorACurso("P-101", "75.01");
        u.asignarProfesorACurso("P-102", "75.15");
        u.asignarProfesorACurso("P-101", "75.20");

        System.out.println("\n== Universidad: Cursos con profesor ==");
        u.listarCursos();

        System.out.println("\nCursos de Ada:");
        u.cursosDeProfesor("P-101").forEach(System.out::println);

        System.out.println("\nReasignar SO a Dijkstra");
        u.asignarProfesorACurso("P-102", "75.20");
        u.listarCursos();
    }
}