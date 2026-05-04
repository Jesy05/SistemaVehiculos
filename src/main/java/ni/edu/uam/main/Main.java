package ni.edu.uam.main;

import ni.edu.uam.modelos.Automovil;
import ni.edu.uam.modelos.Camion;

public class Main {
    public static void main(String[] args) {

        Automovil miAuto = new Automovil("Toyota", "Corolla", 2023, 180, 4, "Gasolina");
        Camion miCamion = new Camion("Volvo", "FH16", 2021, 120, 30.5, 6);

        miAuto.encender();
        miAuto.mostrarInformacion();

        System.out.println("\n--------------------------\n");

        miCamion.encender();
        miCamion.mostrarInformacion();
    }
}