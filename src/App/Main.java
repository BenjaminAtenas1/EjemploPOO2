package App;

import Model.Personaje;
import Model.Guerrero;
import Model.Mago;
import Model.Arma;

public class Main {

    public static void main(String[] args) {
        Personaje personaje1 = new Personaje();
        Personaje personaje2 = new Personaje();

        Arma armaMago = new Arma();
        Arma armaGuerrero = new Arma();

        personaje1.setNombre("Unikov");
        personaje1.setNivel(150);
        personaje1.setVida(500);

        personaje2.setNombre("Ratwiz");
        personaje2.setNivel(150);
        personaje2.setVida(500);

        armaMago.setNombreArma("Bastón antiguo");
        armaGuerrero.setNombreArma("Gran garrote");

        armaMago.setDañoArma(100);
        armaGuerrero.setDañoArma(120);

        personaje1.setArma(armaGuerrero);
        personaje2.setArma(armaMago);

        System.out.println(personaje1.toString());
        System.out.println(personaje2.toString());
    }
}