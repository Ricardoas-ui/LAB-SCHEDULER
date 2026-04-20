import java.util.ArrayList;

public class Gestor<T> {
    private ArrayList<T> lista;

    public Gestor() {
        lista = new ArrayList<>();
    }

    public boolean agregar(T obj) {
        if (!lista.contains(obj)) {
            lista.add(obj);
            return true;
        }
        return false;
    }

    public void eliminar(T obj) {
        lista.remove(obj);
    }

    public ArrayList<T> getLista() {
        return lista;
    }
}