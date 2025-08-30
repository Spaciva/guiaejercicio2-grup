// gui/FormularioSmartTV.java
package gui;

import excepciones.ErrorDeDatoException;
import modelo.Fabricante;
import servicio.ServicioFabricante;
import servicio.ServicioSmartTV;

import javax.swing.*;
import java.awt.*;

public class FormularioSmartTV extends JInternalFrame {
    private ServicioSmartTV servicioTV;
    private ServicioFabricante servicioFabricante;
    private Runnable callback;

    public FormularioSmartTV(ServicioSmartTV servicioTV, ServicioFabricante servicioFabricante, Runnable callback) {
        super("Nueva SmartTV", true, true, true, true);
        this.servicioTV = servicioTV;
        this.servicioFabricante = servicioFabricante;
        this.callback = callback;

        JTextField txtModelo = new JTextField(15);
        JTextField txtPulgadas = new JTextField(5);
        JComboBox<Fabricante> cbFabricante = new JComboBox<>(servicioFabricante.listar().toArray(new Fabricante[0]));
        JButton btnGuardar = new JButton("Guardar");

        setLayout(new GridLayout(4, 2));
        add(new JLabel("Modelo:")); add(txtModelo);
        add(new JLabel("Pulgadas:")); add(txtPulgadas);
        add(new JLabel("Fabricante:")); add(cbFabricante);
        add(new JLabel("")); add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            try {
                int pulgadas = Integer.parseInt(txtPulgadas.getText());
                servicioTV.agregar(txtModelo.getText(), pulgadas, (Fabricante) cbFabricante.getSelectedItem());
                JOptionPane.showMessageDialog(this, "SmartTV agregada");
                callback.run();
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Número inválido", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (ErrorDeDatoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        pack();
    }
}
