package com.spring.vehiculos;

public class Auto extends Vehiculo {
    private int numeroPuertas;
    private String tipoTransmision;
    private boolean tieneAireAcondicionado;

    public Auto(String marca, String modelo, int año, double precio, int kilometraje,
                int numeroPuertas, String tipoTransmision, boolean tieneAireAcondicionado) {
        super(marca, modelo, año, precio, kilometraje);
        this.numeroPuertas = numeroPuertas;
        this.tipoTransmision = tipoTransmision;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }

    public int getNumeroPuertas() { return numeroPuertas; }
    public String getTipoTransmision() { return tipoTransmision; }
    public boolean isTieneAireAcondicionado() { return tieneAireAcondicionado; }

    @Override
    public String obtenerTipoVehiculo() {
        return "AUTOMÓVIL";
    }

    @Override
    public String obtenerDetalles() {
        return "Tipo: " + obtenerTipoVehiculo() +
                "\nMarca y Modelo: " + getMarca() + " " + getModelo() +
                "\nAño: " + getAño() + " (Antigüedad: " + calcularAntiguedad() + " años)" +
                "\nPrecio: $" + getPrecio() +
                "\nKilometraje: " + getKilometraje() + " km" +
                "\nPuertas: " + numeroPuertas +
                "\nTransmisión: " + tipoTransmision +
                "\nAire acondicionado: " + (tieneAireAcondicionado ? "Sí" : "No") +
                "\nEstado: " + (isVendido() ? "Vendido" : "Disponible");
    }

    public boolean esCompacto() {
        return numeroPuertas == 2 || numeroPuertas == 3;
    }
}
