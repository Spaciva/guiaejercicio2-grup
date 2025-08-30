// servicio/ServicioFabricante.java
package servicio;

import excepciones.ErrorDeDatoException;
import modelo.Fabricante;
import java.util.ArrayList;
import java.util.List;

public class ServicioFabricante {
    private List<Fabricante> fabricantes = new ArrayList<>();

    public void agregar(String nombre, String pais) throws ErrorDeDatoException {
        if (nombre == null || nombre.isBlank()) throw new ErrorDeDatoException("Nombre vacío");
        if (pais == null || pais.isBlank()) throw new ErrorDeDatoException("País vacío");
        fabricantes.add(new Fabricante(nombre, pais));
    }

    public List<Fabricante> listar() {
        return fabricantes;
    }
}

