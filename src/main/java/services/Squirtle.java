package services;

import interfaces.IAgua;
import model.Pokemon;

public class Squirtle extends Pokemon implements IAgua {
    public Squirtle() {
    }

    @Override
    public void atacarHidrobomba() {
        System.out.println("Soy Squirtle y estoy implementando Hidrobomba!");
    }

    @Override
    public void atacarPistolaAgua() {
        System.out.println("Soy Squirtle y estoy implementando PistolaAgua!");
    }

    @Override
    public void atacarBurbuja() {
        System.out.println("Soy Squirtle y estoy implementando Burbuja!");
    }

    @Override
    public void atacarHidropulso() {
        System.out.println("Soy Squirtle y estoy implementando Hidropulso!");
    }

    @Override
    public void atacarPlacaje() {
        System.out.println("Soy Squirtle y estoy atacando con placaje!");
    }

    @Override
    public void atacarArañazos() {
        System.out.println("Soy Squirtle y estoy atacando con arañazo!");
    }

    @Override
    public void atacarMordisco() {
        System.out.println("Soy Squirtle y estoy atacando con mordizco!");
    }
}
