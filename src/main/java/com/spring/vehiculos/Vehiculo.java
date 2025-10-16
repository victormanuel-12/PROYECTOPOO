package com.spring.vehiculos;

public abstract class Vehiculo {

    private String marca;
    private String modelo;
    private int año;
    private double precio;
    private boolean vendido;
    private int kilometraje;

    public Vehiculo(String marca, String modelo, int año, double precio, int kilometraje) {
        this.marca = marca; //ingresa el valor de la marca
        this.modelo = modelo;//ingresa el valor del modelo
        this.año = año;//ingresa el valor del año correspondiente
        this.precio = precio;//ingresa el precio del vehiculo
        this.kilometraje = kilometraje;//ingresa el kilometraje del vehiculo
        this.vendido = false;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAño() { return año; }
    public double getPrecio() { return precio; }
    public boolean isVendido() { return vendido; }
    public int getKilometraje() { return kilometraje; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setVendido(boolean vendido) { this.vendido = vendido; }
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje; }

    public void marcarComoVendido() {
        this.vendido = true;
        System.out.println("✓ Vehículo vendido: " + marca + " " + modelo);
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 50) {
            System.out.println("❌ Porcentaje inválido (debe estar entre 0 y 50)");
            return;
        }
        double descuento = precio * porcentaje / 100;
        precio -= descuento;
        System.out.println("Descuento aplicado: " + porcentaje + "% - Nuevo precio: $" + precio);
    }

    public int calcularAntiguedad() {
        return 2025 - año;
    }

    public abstract String obtenerTipoVehiculo();
    public abstract String obtenerDetalles();
}
