package com.spring.vehiculos;

public class Camioneta extends Vehiculo {
    private double capacidadCarga;
    private String traccion;
    private int numeroAsientos;

    public Camioneta(String marca, String modelo, int año, double precio, int kilometraje,
                     double capacidadCarga, String traccion, int numeroAsientos) {
        super(marca, modelo, año, precio, kilometraje);
        this.capacidadCarga = capacidadCarga;
        this.traccion = traccion;
        this.numeroAsientos = numeroAsientos;
    }

    public double getCapacidadCarga() { return capacidadCarga; }
    public String getTraccion() { return traccion; }
    public int getNumeroAsientos() { return numeroAsientos; }

    @Override
    public String obtenerTipoVehiculo() {
        return "CAMIONETA";
    }

    @Override
    public String obtenerDetalles() {
        return "Tipo: " + obtenerTipoVehiculo() +
                "\nMarca y Modelo: " + getMarca() + " " + getModelo() +
                "\nAño: " + getAño() + " (Antigüedad: " + calcularAntiguedad() + " años)" +
                "\nPrecio: $" + getPrecio() +
                "\nKilometraje: " + getKilometraje() + " km" +
                "\nCapacidad de carga: " + capacidadCarga + " toneladas" +
                "\nTracción: " + traccion +
                "\nAsientos: " + numeroAsientos +
                "\nEstado: " + (isVendido() ? "Vendido" : "Disponible");
    }

    public boolean esDobleTraccion() {
        return traccion.equalsIgnoreCase("4x4");
    }
}