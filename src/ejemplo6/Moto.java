package ejemplo6;

import java.awt.*;

public class Moto extends Vehiculo implements TransportableAvion, Comparable<Moto>{


    private boolean tieneSidecar;

    public Moto(String marca, String modelo, Color color, int km, boolean itvOk, boolean tieneSidecar){

        super(marca,modelo, color, km, itvOk);
        this.tieneSidecar = tieneSidecar;

    }

    @Override
    public void limpiezaTotal() {
        System.out.println("Manguerazo suave con jabón neutro y engrasar la cadena");
    }

    @Override
    public String toString() {
        return "Moto{" + super.toString() +
                "tieneSidecar=" + tieneSidecar +
                '}';
    }

    @Override
    public void preparaParaVuelo() {
        System.out.println("Métela en una caja de madera después de sacarle la gasolina");
    }

    @Override
    public double costeVuelo(int km) {
        return 2.25*km;
    }

    @Override
    public int compareTo(Moto moto) {
        return this.getKm() - moto.getKm();
    }
}
