// servicio/ServicioSmartTV.java
package servicio;

import excepciones.ErrorDeDatoException;
import modelo.Fabricante;
import modelo.SmartTV;
import java.util.ArrayList;
import java.util.List;

public class ServicioSmartTV {
    private List<SmartTV> tvs = new ArrayList<>();

    public void agregar(String modelo, int pulgadas, Fabricante fabricante) throws ErrorDeDatoException {
        if (modelo == null || modelo.isBlank()) throw new ErrorDeDatoException("Modelo vacío");
        if (pulgadas <= 0) throw new ErrorDeDatoException("Pulgadas inválidas");
        if (fabricante == null) throw new ErrorDeDatoException("Fabricante inválido");
        tvs.add(new SmartTV(modelo, pulgadas, fabricante));
    }

    public List<SmartTV> listar() {
        return tvs;
    }
}
