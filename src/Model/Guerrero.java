package Model;

public class Guerrero extends Personaje{
    private int fuerza;

    public Guerrero(){

    }

    public Guerrero(String nombre, int vida, int nivel, Arma arma, int fuerza) {
        super(nombre, vida, nivel, arma);
        this.fuerza = fuerza;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    @Override
    public void accionAtacar(){
        System.out.println("El personaje " + getNombre() + " golpea con " + getArma().getNombreArma() + " causando " + getArma().getDañoArma() + " de daño.");

    }
}

