package com.spring.concesionario;

import com.spring.cliente.Cliente;
import com.spring.vehiculos.Vehiculo;

public class Concesionario {
    private String nombreConcesionario;
    private Vehiculo[] vehiculos;
    private Cliente[] clientes;
    private int contadorVehiculos;
    private int contadorClientes;
    private final double COMISION_VENTA=0.03;


    public Concesionario(String nombreConcesionario) {
        this.nombreConcesionario = nombreConcesionario;
        this.vehiculos = new Vehiculo[50];
        this.clientes = new Cliente[30];
        this.contadorVehiculos = 0;
        this.contadorClientes = 0;
    }

    public void agregarVehiculo(Vehiculo vehiculo) {
        if (contadorVehiculos < vehiculos.length) {
            vehiculos[contadorVehiculos] = vehiculo;
            contadorVehiculos++;
            System.out.println("Vehículo agregadoexitosamente: " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        } else {
            System.out.println("No hay espacio para más vehículos.");
        }
    }

    public void registrarCliente(Cliente cliente) {
        if (contadorClientes < clientes.length) {
            clientes[contadorClientes] = cliente;
            contadorClientes++;
            System.out.println("Cliente registrado: " + cliente.getNombre());
        } else {
            System.out.println("No se pueden registrar más clientes.");
        }
    }

    public Vehiculo buscarVehiculo(String marca, String modelo) {
        for (int i = 0; i < contadorVehiculos; i++) {
            Vehiculo v = vehiculos[i];
            if (v.getMarca().equalsIgnoreCase(marca) && v.getModelo().equalsIgnoreCase(modelo)) {
                return v;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String cedula) {
        for (int i = 0; i < contadorClientes; i++) {
            Cliente c = clientes[i];
            if (c.getCedula().equalsIgnoreCase(cedula)) {
                return c;
            }
        }
        return null;
    }

    public void mostrarInventario() {
        System.out.println("\n Vehículos DISPONIBLES ");
        for (int i = 0; i < contadorVehiculos; i++) {
            if (!vehiculos[i].isVendido()) {
                System.out.println(vehiculos[i].obtenerDetalles());
                System.out.println(" ");
            }
        }

        System.out.println("\n Vehículos VENDIDOS ");
        for (int i = 0; i < contadorVehiculos; i++) {
            if (vehiculos[i].isVendido()) {
                System.out.println(vehiculos[i].obtenerDetalles());
                System.out.println(" ");
            }
        }
    }

    public void mostrarVehiculosDisponibles() {
        System.out.println("\nVehículos disponibles para la venta");
        for (int i = 0; i < contadorVehiculos; i++) {
            Vehiculo v = vehiculos[i];
            if (!v.isVendido()) {
                System.out.println(v.obtenerTipoVehiculo() + " - " + v.getMarca() + " " + v.getModelo() + " - $" + v.getPrecio());
            }
        }
    }

    public void mostrarClientesRegistrados() {
        System.out.println("\n Clientes Registrados ");
        for (int i = 0; i < contadorClientes; i++) {
            System.out.println(clientes[i].toString());
            System.out.println(" ");
        }
    }

    public void realizarVenta(String cedulaCliente, String marca, String modelo) {
        Cliente cliente = buscarCliente(cedulaCliente);
        Vehiculo vehiculo = buscarVehiculo(marca, modelo);

        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        if (vehiculo == null) {
            System.out.println("Vehículo no encontrado.");
            return;
        }
        if (vehiculo.isVendido()) {
            System.out.println("El vehículo ya está vendido.");
            return;
        }
        if (!cliente.puedePagar(vehiculo.getPrecio())) {
            System.out.println("El cliente no tiene presupuesto suficiente.");
            return;
        }

        vehiculo.marcarComoVendido();
        cliente.realizarCompra(vehiculo.getPrecio());

        double comision = vehiculo.getPrecio() * COMISION_VENTA;
        System.out.println("✅ Venta realizada con éxito.");
        System.out.println("Comisión generada: $" + comision);
    }

    public void aplicarDescuentoMasivo(String tipoVehiculo, double porcentaje) {
        for (int i = 0; i < contadorVehiculos; i++) {
            Vehiculo v = vehiculos[i];
            if (!v.isVendido() && v.obtenerTipoVehiculo().equalsIgnoreCase(tipoVehiculo)) {
                v.aplicarDescuento(porcentaje);
            }
        }
    }

    public void generarReporte() {
        int vendidos = 0;
        double totalVentas = 0;
        Vehiculo masCaro = null;
        Vehiculo masBarato = null;

        for (int i = 0; i < contadorVehiculos; i++) {
            Vehiculo v = vehiculos[i];
            if (v.isVendido()) {
                vendidos++;
                totalVentas += v.getPrecio();
            } else {
                if (masBarato == null || v.getPrecio() < masBarato.getPrecio()) {
                    masBarato = v;
                }
            }
            if (masCaro == null || v.getPrecio() > masCaro.getPrecio()) {
                masCaro = v;
            }
        }

        System.out.println("\n REPORTE DEL CONCESIONARIO");
        System.out.println("Total de vehículos: " + contadorVehiculos);
        System.out.println("Vehículos vendidos: " + vendidos);
        System.out.println("Vehículos disponibles: " + (contadorVehiculos - vendidos));
        System.out.println("Clientes registrados: " + contadorClientes);
        System.out.println("Vehículo más caro: " + (masCaro != null ? masCaro.getMarca() + " " + masCaro.getModelo() + " - $" + masCaro.getPrecio() : "N/A"));
        System.out.println("Vehículo más barato disponible: " + (masBarato != null ? masBarato.getMarca() + " " + masBarato.getModelo() + " - $" + masBarato.getPrecio() : "N/A"));
        System.out.println("Total dinero generado en ventas: $" + totalVentas);
    }
}
