package interfaces;

@FunctionalInterface // para especificar que es una interfaz funcional, que la funcion lambda implementara
public interface Mensajero {
    public void emitirMensaje(String nombre, int edad);
}
