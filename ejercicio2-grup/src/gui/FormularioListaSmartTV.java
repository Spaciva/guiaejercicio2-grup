// gui/FormularioListaSmartTV.java
package gui;

import modelo.SmartTV;
import servicio.ServicioFabricante;
import servicio.ServicioSmartTV;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormularioListaSmartTV extends JInternalFrame {
    private ServicioSmartTV servicioTV;
    private ServicioFabricante servicioFabricante;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public FormularioListaSmartTV(ServicioSmartTV servicioTV, ServicioFabricante servicioFabricante) {
        super("Lista SmartTV", true, true, true, true);
        this.servicioTV = servicioTV;
        this.servicioFabricante = servicioFabricante;

        modeloTabla = new DefaultTableModel(new Object[]{"Modelo", "Pulgadas", "Fabricante"}, 0);
        tabla = new JTable(modeloTabla);

        JButton btnNuevo = new JButton("Nueva SmartTV");
        btnNuevo.addActionListener(e -> {
            FormularioSmartTV form = new FormularioSmartTV(servicioTV, servicioFabricante, this::cargarDatos);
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
        for (SmartTV tv : servicioTV.listar()) {
            modeloTabla.addRow(new Object[]{tv.getModelo(), tv.getPulgadas(), tv.getFabricante().toString()});
        }
    }
}
