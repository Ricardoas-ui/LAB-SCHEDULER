import java.util.LinkedList;
import java.util.Queue;

public class Laboratorio {
    private String id;
    private String nombre;
    private int capacidad;
    private int disponibles;
    private Queue<Estudiante> colaEspera;

    public Laboratorio(String id, String nombre, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.disponibles = capacidad;
        this.colaEspera = new LinkedList<>();
    }

    public boolean hayDisponibilidad() {
        return disponibles > 0;
    }

    public void ocuparEspacio() {
        if (disponibles > 0) {
            disponibles--;
        }
    }

    public void liberarEspacio() {
        disponibles++;
    }

    public void agregarCola(Estudiante e) {
        colaEspera.add(e);
    }

    public Estudiante atenderCola() {
        return colaEspera.poll();
    }

    public int getDisponibles() {
        return disponibles;
    }

    public String getNombre() {
        return nombre;
    }
}
