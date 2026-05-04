package ni.edu.uam.modelos;

public class Automovil extends Vehiculo {
    private int numeroPuertas;
    private String tipoCombustible;

    public Automovil(String marca, String modelo, int anio, int velocidadMaxima, int numeroPuertas, String tipoCombustible) {
        super(marca, modelo, anio, velocidadMaxima);

        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();

        System.out.println("Número de puertas: " + numeroPuertas);
        System.out.println("Combustible: " + tipoCombustible);
    }
}