// gui/FormularioListaFabricante.java
package gui;

import modelo.Fabricante;
import servicio.ServicioFabricante;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormularioListaFabricante extends JInternalFrame {
    private ServicioFabricante servicio;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public FormularioListaFabricante(ServicioFabricante servicio) {
        super("Lista Fabricantes", true, true, true, true);
        this.servicio = servicio;

        modeloTabla = new DefaultTableModel(new Object[]{"Nombre", "País"}, 0);
        tabla = new JTable(modeloTabla);

        JButton btnNuevo = new JButton("Nuevo Fabricante");
        btnNuevo.addActionListener(e -> {
            FormularioFabricante form = new FormularioFabricante(servicio, this::cargarDatos);
            getParent().add(form);
            form.setVisible(true);
        });

        setLayout(new BorderLayout());
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(btnNuevo, BorderLayout.SOUTH);

        cargarDatos();
        pack();
    }

    private void cargarDatos() {
        modeloTabla.setRowCount(0);
        for (Fabricante f : servicio.listar()) {
            modeloTabla.addRow(new Object[]{f.getNombre(), f.getPais()});
        }
    }
}
