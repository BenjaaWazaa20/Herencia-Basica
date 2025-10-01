package mx.edu.itses.poo.ibmy.herencia1;
public class Barco extends Acuatico {
    public Barco(String nombre) {
        super(nombre);
    }

    // Método específico
    public void prenderMotor() {
        System.out.println(nombreVehiculo + ": Encendiendo el motor del barco.");
    }
}