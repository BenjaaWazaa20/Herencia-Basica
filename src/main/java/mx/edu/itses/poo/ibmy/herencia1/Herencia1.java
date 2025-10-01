package mx.edu.itses.poo.ibmy.herencia1;
public class Herencia1 {

    public static void main(String[] args) {
        System.out.println("--- PRUEBA DE LA JERARQUÍA DE VEHÍCULOS ---");

        // 1. Instancia de Barco
        Barco titanic = new Barco("Titanic (Barco)");
        System.out.println("\n*** Barco ***");
        titanic.transportar();      // Método de Vehiculo (Clase Padre)
        titanic.navegar();          // Método de Acuatico
        titanic.prenderMotor();     // Método propio

        // 2. Instancia de Velero
        Velero perlaNegra = new Velero("Perla Negra (Velero)");
        System.out.println("\n*** Velero ***");
        perlaNegra.transportar();   // Método de Vehiculo
        perlaNegra.navegar();       // Método de Acuatico
        perlaNegra.izarVelas();     // Método propio

        // 3. Instancia de Avion
        Avion boeing747 = new Avion("Boeing 747 (Avión)");
        System.out.println("\n*** Avión ***");
        boeing747.transportar();    // Método de Vehiculo
        boeing747.volar();          // Método de Aereo
        boeing747.bajarTrenDeAterrizaje(); // Método propio

        // 4. Instancia de Helicoptero
        Helicoptero apache = new Helicoptero("Apache (Helicóptero)");
        System.out.println("\n*** Helicóptero ***");
        apache.transportar();       // Método de Vehiculo
        apache.volar();             // Método de Aereo
        apache.encenderHelices();   // Método propio

        // 5. Demostración de Polimorfismo (usando Vehiculo como tipo de referencia)
        System.out.println("\n*** Demostración de Polimorfismo (Array de Vehiculos) ***");
        Vehiculo[] flota = {titanic, boeing747, apache};

        for (Vehiculo v : flota) {
            v.transportar();
            // Para llamar a métodos específicos, se necesitaría un 'casting' o 'instanceof'
        }
    }
    
}
