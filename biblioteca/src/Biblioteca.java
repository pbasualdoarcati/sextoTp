import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Biblioteca {
    private final List<Libro> libros = new ArrayList<>();
    public void agregar(Libro l) {
        libros.add(l);
    }

    public void listar() {
        libros.forEach(Libro::mostrar);
    }

    public Libro buscarPorIsbn(String isbn) {
        for (Libro l : libros)
            if (l.getIsbn().equalsIgnoreCase(isbn))
                return l;
        return null;
    }

    public boolean eliminar(String isbn) {
        return libros.removeIf(l -> l.getIsbn().equalsIgnoreCase(isbn));
    }

    public boolean actualizarStock(String isbn, int nuevoStock) {
        Libro l = buscarPorIsbn(isbn);
        if (l == null)
            return false;
        l.setDisponibles(nuevoStock);
        return true;
    }

    public List<Libro> porGenero(GeneroLibro g) {
        List<Libro> r = new ArrayList<>();
        for (Libro l : libros)
            if (l.getGenero() == g)
                r.add(l);
        return r;
    }

    public int totalEjemplares() {
        int total = 0;
        for (Libro l : libros)
            total += l.getDisponibles();
        return total;
    }

    public Libro mayorStock() {
        if (libros.isEmpty())
            return null;
        Libro max = libros.get(0);
        for (Libro l : libros)
            if (l.getDisponibles() > max.getDisponibles())
                max = l;
        return max;
    }

    public List<Libro> porAutor(String texto) {
        String q = texto.toLowerCase();
        List<Libro> r = new ArrayList<>();
        for (Libro l : libros)
            if (l.getAutor().toLowerCase().contains(q))
                r.add(l);
        return r;
    }

    public List<Libro> ordenadosPorTitulo() {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(Comparator.comparing(Libro::getTitulo, String.CASE_INSENSITIVE_ORDER));
        return copia;
    }
}