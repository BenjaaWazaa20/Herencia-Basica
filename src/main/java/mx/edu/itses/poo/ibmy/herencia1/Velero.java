package mx.edu.itses.poo.ibmy.herencia1;
public class Velero extends Acuatico {
    public Velero(String nombre) {
        super(nombre);
    }

    // Método específico
    public void izarVelas() {
        System.out.println(nombreVehiculo + ": Izando las velas para aprovechar el viento.");
    }
}