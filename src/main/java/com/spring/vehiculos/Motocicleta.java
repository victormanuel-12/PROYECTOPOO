package com.spring.vehiculos;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipoMotocicleta;
    private boolean tieneMaletero;

    public Motocicleta(String marca, String modelo, int año, double precio, int kilometraje,
                       int cilindrada, String tipoMotocicleta, boolean tieneMaletero) {
        super(marca, modelo, año, precio, kilometraje);
        this.cilindrada = cilindrada;
        this.tipoMotocicleta = tipoMotocicleta;
        this.tieneMaletero = tieneMaletero;
    }

    public int getCilindrada() { return cilindrada; }
    public String getTipoMotocicleta() { return tipoMotocicleta; }
    public boolean isTieneMaletero() { return tieneMaletero; }

    @Override
    public String obtenerTipoVehiculo() {
        return "MOTOCICLETA";
    }

    @Override
    public String obtenerDetalles() {
        return "Tipo: " + obtenerTipoVehiculo() +
                "\nMarca y Modelo: " + getMarca() + " " + getModelo() +
                "\nAño: " + getAño() + " (Antigüedad: " + calcularAntiguedad() + " años)" +
                "\nPrecio: $" + getPrecio() +
                "\nKilometraje: " + getKilometraje() + " km" +
                "\nCilindrada: " + cilindrada + "cc" +
                "\nTipo de motocicleta: " + tipoMotocicleta +
                "\nMaletero: " + (tieneMaletero ? "Sí" : "No") +
                "\nEstado: " + (isVendido() ? "Vendido" : "Disponible");
    }

    public boolean esAltaCilindrada() {
        return cilindrada >= 600;
    }
}
