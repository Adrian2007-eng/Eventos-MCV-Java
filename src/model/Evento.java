package model;

public class Evento {
    private String nombre;
    private String fecha;

    public Evento(String nombre, String fecha) {
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public String getNombre() { return nombre; }
    public String getFecha() { return fecha; }
}

