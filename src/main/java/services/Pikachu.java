package services;

import interfaces.IElectrico;
import model.Pokemon;

public class Pikachu extends Pokemon implements IElectrico {
    public Pikachu() {
    }

    @Override
    public void atacarImpactrueno() {
        System.out.println("Soy Pikachu y estoy implementando Impactrueno!");
    }

    @Override
    public void atacarPunioTrueno() {
        System.out.println("Soy Pikachu y estoy implementando puño trueno!");
    }

    @Override
    public void atacarRayo() {
        System.out.println("Soy Pikachu y estoy implementando Rayo!");
    }

    @Override
    public void atacarRayoCarga() {
        System.out.println("Soy Pikachu y estoy implementando RayoCarga!");
    }

    @Override
    public void atacarPlacaje() {
        System.out.println("Soy Pikachu y estoy atacando con placaje!");
    }

    @Override
    public void atacarArañazos() {
        System.out.println("Soy Pikachu y estoy atacando con arañazo!");
    }

    @Override
    public void atacarMordisco() {
        System.out.println("Soy Pikachu y estoy atacando con mordisco!");
    }
}
