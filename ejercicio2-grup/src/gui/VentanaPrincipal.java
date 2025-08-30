// gui/VentanaPrincipal.java
package gui;

import servicio.ServicioFabricante;
import servicio.ServicioSmartTV;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {
    private ServicioFabricante servicioFabricante = new ServicioFabricante();
    private ServicioSmartTV servicioSmartTV = new ServicioSmartTV();
    private JDesktopPane desktop = new JDesktopPane();

    public VentanaPrincipal() {
        super("Sistema SmartTV - MDI");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(desktop);

        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Gestión");
        JMenuItem itemFabricantes = new JMenuItem("Fabricantes");
        JMenuItem itemTVs = new JMenuItem("SmartTVs");

        itemFabricantes.addActionListener(e -> {
            FormularioListaFabricante form = new FormularioListaFabricante(servicioFabricante);
            desktop.add(form);
            form.setVisible(true);
        });

        itemTVs.addActionListener(e -> {
            FormularioListaSmartTV form = new FormularioListaSmartTV(servicioSmartTV, servicioFabricante);
            desktop.add(form);
            form.setVisible(true);
        });

        menu.add(itemFabricantes);
        menu.add(itemTVs);
        barra.add(menu);
        setJMenuBar(barra);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
