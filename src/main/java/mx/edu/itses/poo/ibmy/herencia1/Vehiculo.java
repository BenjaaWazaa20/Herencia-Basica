package mx.edu.itses.poo.ibmy.herencia1;
public class Vehiculo {
    // Atributo
    protected String nombreVehiculo;

    // Constructor
    public Vehiculo(String nombre) {
        this.nombreVehiculo = nombre;
    }

    // Método
    public void transportar() {
        System.out.println("El vehiculo " + nombreVehiculo + " está realizando una funcion de transporte.");
    }
}
