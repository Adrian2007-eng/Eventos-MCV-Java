package view;

import controller.EventoController;
import model.Evento;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    private EventoController controller = new EventoController();

    private JTextField txtNombre = new JTextField(10);
    private JTextField txtFecha = new JTextField(10);

    private DefaultListModel<String> modeloLista = new DefaultListModel<>();
    private JList<String> listaEventos = new JList<>(modeloLista);

    public MainView() {
        setTitle("Gestión de Eventos");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Nombre:"));
        add(txtNombre);

        add(new JLabel("Fecha:"));
        add(txtFecha);

        JButton btnAgregar = new JButton("Registrar Evento");
        JButton btnListar = new JButton("Listar Eventos");
        JButton btnEliminar = new JButton("Eliminar Evento");

        add(btnAgregar);
        add(btnListar);
        add(new JScrollPane(listaEventos));
        add(btnEliminar);

        btnAgregar.addActionListener(e -> {
    String nombre = txtNombre.getText();
    String fecha = txtFecha.getText();

    if (nombre.isEmpty() || fecha.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Completa todos los campos");
    } else {
        controller.agregarEvento(nombre, fecha);
        txtNombre.setText("");
        txtFecha.setText("");
    }
});
        
        btnListar.addActionListener(e -> {
            modeloLista.clear();
            for (Evento ev : controller.obtenerEventos()) {
                modeloLista.addElement(ev.getNombre() + " - " + ev.getFecha());
            }
        });

        btnEliminar.addActionListener(e -> {
            int index = listaEventos.getSelectedIndex();
            controller.eliminarEvento(index);
            if (index >= 0) modeloLista.remove(index);
        });
    }

    public static void main(String[] args) {
        new MainView().setVisible(true);
    }
}
