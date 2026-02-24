package model;

public abstract class Pokemon {
    protected int num_pokedex;
    protected String nombrePokemon;
    protected float pesoPokemon;
    protected String sexo;
    protected int temporadaQueAparece;
    protected String tipo;

    protected abstract void atacarPlacaje();
    protected abstract void atacarArañazos();
    protected abstract void atacarMordisco();
}
