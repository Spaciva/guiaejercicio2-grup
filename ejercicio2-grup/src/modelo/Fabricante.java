// modelo/Fabricante.java
package modelo;

public class Fabricante {
    private String nombre;
    private String pais;

    public Fabricante(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
    }

    public String getNombre() { return nombre; }
    public String getPais() { return pais; }

    @Override
    public String toString() {
        return nombre + " (" + pais + ")";
    }
}
