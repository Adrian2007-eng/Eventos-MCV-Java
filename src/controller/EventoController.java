package controller;

import model.Evento;
import java.util.ArrayList;

public class EventoController {

    private ArrayList<Evento> eventos = new ArrayList<>();

    public void agregarEvento(String nombre, String fecha) {
        eventos.add(new Evento(nombre, fecha));
    }

    public ArrayList<Evento> obtenerEventos() {
        return eventos;
    }

    public void eliminarEvento(int index) {
        if (index >= 0 && index < eventos.size()) {
            eventos.remove(index);
        }
    }
}
