// modelo/SmartTV.java
package modelo;

public class SmartTV {
    private String modelo;
    private int pulgadas;
    private Fabricante fabricante;

    public SmartTV(String modelo, int pulgadas, Fabricante fabricante) {
        this.modelo = modelo;
        this.pulgadas = pulgadas;
        this.fabricante = fabricante;
    }

    public String getModelo() { return modelo; }
    public int getPulgadas() { return pulgadas; }
    public Fabricante getFabricante() { return fabricante; }
}
