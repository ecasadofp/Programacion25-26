public class Pizza {

    private static int numPedidas = 0;
    private static int numServidas = 0;
    private String dimension;
    private String tipo;
    private String estado;

    public Pizza(String tipo, String dimension){

        this.tipo = tipo;
        this.dimension = dimension;
        this.estado = "pedida";
        numPedidas++;

    }

    public boolean sirve(){

        if(estado.equals("pedida")) {

            estado = "servida";
            numServidas++;
            return true;
        }

            System.out.println("esa pizza ya se ha servido");
            return false;


    }

    @Override

    public String toString(){

        return "pizza " + this.tipo + " " + this.dimension + ", " + this.estado;

    }

    public static int getTotalPedidas(){

        return numPedidas;
    }

    public static int getTotalServidas(){

        return numServidas;
    }

}

