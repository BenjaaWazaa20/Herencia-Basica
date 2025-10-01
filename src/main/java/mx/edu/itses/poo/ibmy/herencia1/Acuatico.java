package mx.edu.itses.poo.ibmy.herencia1;
public class Acuatico extends Vehiculo {
    // Atributo
    protected String nombreAcuatico;

    // Constructor
    public Acuatico(String nombre) {
        super(nombre); // Llama al constructor de Vehiculo
        this.nombreAcuatico = nombre;
    }

    // Método
    public void navegar() {
        System.out.println(nombreAcuatico + " está navegando sobre el agua.");
    }
}