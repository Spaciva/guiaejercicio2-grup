// gui/FormularioFabricante.java
package gui;

import excepciones.ErrorDeDatoException;
import servicio.ServicioFabricante;

import javax.swing.*;
import java.awt.*;

public class FormularioFabricante extends JInternalFrame {
    private ServicioFabricante servicio;
    private Runnable callback;

    public FormularioFabricante(ServicioFabricante servicio, Runnable callback) {
        super("Nuevo Fabricante", true, true, true, true);
        this.servicio = servicio;
        this.callback = callback;

        JTextField txtNombre = new JTextField(15);
        JTextField txtPais = new JTextField(15);
        JButton btnGuardar = new JButton("Guardar");

        setLayout(new GridLayout(3, 2));
        add(new JLabel("Nombre:")); add(txtNombre);
        add(new JLabel("País:")); add(txtPais);
        add(new JLabel("")); add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            try {
                servicio.agregar(txtNombre.getText(), txtPais.getText());
                JOptionPane.showMessageDialog(this, "Fabricante agregado");
                callback.run();
                dispose();
            } catch (ErrorDeDatoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        pack();
    }
}
