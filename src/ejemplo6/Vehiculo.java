package ejemplo6;

import java.awt.*;

public abstract class Vehiculo {

    private String marca;
    private String modelo;
    private Color color;
    private int km;
    private boolean itvOk;

    public Vehiculo(String marca, String modelo, Color color, int km, boolean itvOK){

        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.km = km;
        this.itvOk = itvOK;

    }


    public boolean trucarKm(int nuevosKm){

        this.km = nuevosKm;
        return true;
    }

    public abstract void limpiezaTotal();

    @Override
    public String toString() {
        return
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", color=" + color +
                ", km=" + km +
                ", itvOk=" + itvOk;
    }

    public int getKm(){
        return this.km;
    }
}
