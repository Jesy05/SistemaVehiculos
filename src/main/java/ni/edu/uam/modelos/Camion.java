package ni.edu.uam.modelos;

public class Camion extends Vehiculo {
    private double capacidadCargaToneladas;
    private int numeroEjes;

    public Camion(String marca, String modelo, int anio, int velocidadMaxima, double capacidadCargaToneladas, int numeroEjes) {
        super(marca, modelo, anio, velocidadMaxima);
        this.capacidadCargaToneladas = capacidadCargaToneladas;
        this.numeroEjes = numeroEjes;
    }

    @Override
    public void encender() {
        System.out.println("Calentando motor diésel...");
        super.encender();
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Capacidad de carga: " + capacidadCargaToneladas + " Toneladas");
        System.out.println("Número de ejes: " + numeroEjes);
    }
}