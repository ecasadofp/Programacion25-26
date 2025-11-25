package ejemplo6;

import java.awt.*;

public class Camion extends Vehiculo{

    private int cargaUtil;
    private int numEjes;

    public Camion(String marca, String modelo, Color color, int km, boolean itvOK, int cargaUtil, int numEjes) {
        super(marca, modelo, color, km, itvOK);
        this.cargaUtil = cargaUtil;
        this.numEjes = numEjes;
    }

    @Override
    public void limpiezaTotal() {
        System.out.println("Manguera a presión por el exterior, aspiración interior y desinfección de la caja");
    }
}
