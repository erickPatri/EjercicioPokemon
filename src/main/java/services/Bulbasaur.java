package services;

import interfaces.IPlanta;
import model.Pokemon;

public class Bulbasaur extends Pokemon implements IPlanta {
    public Bulbasaur() {
    }

    @Override
    public void atacarParalizar() {
        System.out.println("Soy Bulbasaur y estoy implementando paralizar!");
    }

    @Override
    public void atacarDrenaje() {
        System.out.println("Soy Bulbasaur y estoy implementando drenaje!");
    }

    @Override
    public void atacarHojaAfilada() {
        System.out.println("Soy Bulbasaur y estoy implementando Hoja Afilada!");
    }

    @Override
    public void atacarLatigoCepa() {
        System.out.println("Soy Bulbasaur y estoy implementando Látigo Cepa!");
    }

    @Override
    public void atacarPlacaje() {
        System.out.println("Soy Bulbasaur y estoy atacando con placaje!");
    }

    @Override
    public void atacarArañazos() {
        System.out.println("Soy Bulbasaur y estoy atacando con arañazos!");
    }

    @Override
    public void atacarMordisco() {
        System.out.println("Soy Bulbasaur y estoy atacando con mordisco!");
    }
}
