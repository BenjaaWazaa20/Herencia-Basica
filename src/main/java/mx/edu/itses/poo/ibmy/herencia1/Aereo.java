package mx.edu.itses.poo.ibmy.herencia1;
public class Aereo extends Vehiculo {
    // Atributo
    protected String nombreAereo;

    // Constructor
    public Aereo(String nombre) {
        super(nombre); // Llama al constructor de Vehiculo
        this.nombreAereo = nombre;
    }

    // Método
    public void volar() {
        System.out.println(nombreAereo + " está volando por el aire.");
    }
}