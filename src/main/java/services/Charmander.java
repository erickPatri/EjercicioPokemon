package services;


import interfaces.IFuego;
import model.Pokemon;

public class Charmander extends Pokemon implements IFuego {
    public Charmander() {
    }

    @Override
    public void atacarPlacaje() {
        System.out.println("Soy Charmander y estoy atacando con placaje!");
    }

    @Override
    public void atacarArañazos() {
        System.out.println("Soy Charmander y estoy atacando con arañazos!");
    }

    @Override
    public void atacarMordisco() {
        System.out.println("Soy Charmander y estoy atacando con mordisco!");
    }

    @Override
    public void atacarPunioFuego() {
        System.out.println("Soy Charmanden y estoy implementando Puño Fuego!");
    }

    @Override
    public void atacarAscuas() {
        System.out.println("Soy Charmanden y estoy implementando Ascuas!");
    }

    @Override
    public void atacarLanzallamas() {
        System.out.println("Soy Charmanden y estoy implementando Lanza Llamas!");
    }
}
