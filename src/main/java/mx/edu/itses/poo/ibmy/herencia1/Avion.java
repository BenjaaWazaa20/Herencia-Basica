package mx.edu.itses.poo.ibmy.herencia1;
public class Avion extends Aereo {
    public Avion(String nombre) {
        super(nombre);
    }

    // Método específico
    public void bajarTrenDeAterrizaje() {
        System.out.println(nombreVehiculo + ": Bajando el tren de aterrizaje, preparándose para aterrizar.");
    }
}