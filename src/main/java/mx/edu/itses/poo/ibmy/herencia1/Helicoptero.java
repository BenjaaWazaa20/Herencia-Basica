package mx.edu.itses.poo.ibmy.herencia1;
public class Helicoptero extends Aereo {
    public Helicoptero(String nombre) {
        super(nombre);
    }

    // Método específico
    public void encenderHelices() {
        System.out.println(nombreVehiculo + ": Las hélices están encendidas y girando.");
    }
}