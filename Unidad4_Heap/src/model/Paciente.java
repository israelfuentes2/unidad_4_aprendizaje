package model;

public class Paciente {
    private String nombre;
    private int prioridad;
    private long llegada;

    public Paciente(String nombre, int prioridad, long llegada) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.llegada = llegada;
    }

    public String getNombre() { return nombre; }
    public int getPrioridad() { return prioridad; }
    public long getLlegada() { return llegada; }

    @Override
    public String toString() {
        return "[Paciente: " + nombre + ", prioridad=" + prioridad + ", llegada=" + llegada + "]";
    }
}
