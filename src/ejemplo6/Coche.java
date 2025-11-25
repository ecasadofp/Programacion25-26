package ejemplo6;

import java.awt.*;

public class Coche extends Vehiculo{

    public Coche(String marca, String modelo, Color color, int km, boolean itvOk, boolean es4wd, boolean esCabrio){

        super(marca, modelo, color, km, itvOk);
        this.es4wd = es4wd;
        this.esCabrio = esCabrio;

    }


    private boolean es4wd;
    private boolean esCabrio;

    @Override
    public void limpiezaTotal(){

        System.out.println("Aspirador por dentro, cremita en el salpidadero y tunel de lavado");

    }



}
