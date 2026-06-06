package Model;

public class Mago extends Personaje{
    private int magia;

    public Mago(){

    }

    public Mago(String nombre, int vida, int nivel, Arma arma, int magia) {
        super(nombre, vida, nivel, arma);
        this.magia = magia;
    }

    public int getMagia() {
        return magia;
    }

    public void setMagia(int magia) {
        this.magia = magia;
    }

    @Override
    public void accionAtacar(){
        System.out.println("El personaje " + getNombre() + " ataca con su arma mágica " + getArma().getNombreArma() + " causando " + getArma().getDañoArma());
    }
}
