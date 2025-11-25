package ejemplo6;

import java.awt.*;
import java.util.ArrayList;

public class UsoVehiculos {

    public static void main(String[] args) {

        ArrayList<Vehiculo> miflota = new ArrayList<>();

        miflota.add(new Moto("Kawa", "Ninja", Color.GREEN, 20000, true, false));
        miflota.add(new Coche("Renault", "Megane", Color.RED, 400000, true, false, false));

        miflota.get(0).trucarKm(10000);


        for(Vehiculo v: miflota)
            v.limpiezaTotal();

        System.out.println("Estos son mis vehículos");

        for(Vehiculo v:miflota)
            System.out.println(v);

    }


}
