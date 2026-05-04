package ni.edu.uam.modelos;

public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;
    protected int velocidadMaxima;

    public Vehiculo(String marca, String modelo, int anio, int velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void encender() {
        System.out.println("El vehículo " + marca + " " + modelo + " se ha encendido.");
    }

    public void apagar() {
        System.out.println("El vehículo " + marca + " se ha apagado.");
    }

    public void mostrarInformacion() {
        System.out.println("--- Información del Vehículo ---");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Velocidad Máxima: " + velocidadMaxima + " km/h");
    }
}