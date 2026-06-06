package Model;

public class Arma{
    private String nombreArma;
    private int dañoArma;

    public Arma(){

    }

    public Arma(String nombreArma, int dañoArma) {
        this.nombreArma = nombreArma;
        this.dañoArma = dañoArma;
    }

    public String getNombreArma() {
        return nombreArma;
    }

    public void setNombreArma(String nombreArma) {
        this.nombreArma = nombreArma;
    }

    public int getDañoArma() {
        return dañoArma;
    }

    public void setDañoArma(int dañoArma) {
        this.dañoArma = dañoArma;
    }

    @Override
    public String toString(){
        return "El personaje usa el arma " + nombreArma + " que hace " + dañoArma + " de daño.";
    }
}

