package com.spring.cliente;

public class Cliente {
    private String nombre;
    private String cedula;
    private String telefono;
    private double presupuesto;
    private int vehiculosComprados;

    private static int totalClientes = 0;

    public Cliente(String nombre, String cedula, String telefono, double presupuesto) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.presupuesto = presupuesto;
        this.vehiculosComprados = 0;
        totalClientes++;
    }

    public String getNombre() {return nombre;}

    public String getCedula() {return cedula;}

    public String getTelefono() {return telefono;}

    public double getPresupuesto() {return presupuesto;}

    public int getVehiculosComprados() {return vehiculosComprados;}

    public void setPresupuesto(double presupuesto) {this.presupuesto = presupuesto;}

    public static int getTotalClientes() {return totalClientes;}
    public boolean puedePagar(double monto) {return presupuesto >= monto;}

    public void realizarCompra(double monto) {
        if (puedePagar(monto)) {
            presupuesto -= monto;
            vehiculosComprados++;
            System.out.println("✅ Compra realizada por " + nombre + " - Monto: $" + monto);
        } else {
            System.out.println("❌ " + nombre + " no tiene presupuesto suficiente para pagar $" + monto);
        }
    }
    public void agregarPresupuesto(double monto) {
        presupuesto += monto;
        System.out.println("Nuevo presupuesto de " + nombre + ": $" + presupuesto);
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre +
                "\nCédula: " + cedula +
                "\nTeléfono: " + telefono +
                "\nPresupuesto: $" + presupuesto +
                "\nVehículos Comprados: " + vehiculosComprados;
    }
}
