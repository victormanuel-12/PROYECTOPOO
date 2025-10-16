package com.spring;

import com.spring.cliente.Cliente;
import com.spring.concesionario.Concesionario;
import com.spring.vehiculos.Auto;
import com.spring.vehiculos.Camioneta;
import com.spring.vehiculos.Motocicleta;

public class SistemaConcesionario {
    public static void main(String[] args) {

        Concesionario concesionario = new Concesionario("MotorWorld Elite");

        Auto auto1 = new Auto("BMW", "Serie 3", 2024, 42000.0, 20000, 4, "Automática", true);
        Auto auto2 = new Auto("Kia", "Rio", 2020, 18000.0, 13000, 4, "Manual", false);
        Auto auto3 = new Auto("Hyundai", "Elantra", 2021, 22000.0, 14000, 4, "Automática", true);

        Motocicleta moto1 = new Motocicleta("Ducati", "Monster", 2023, 15000.0, 8000, 937, "Deportiva", true);
        Motocicleta moto2 = new Motocicleta("Suzuki", "GSX-R600", 2022, 12000.0, 6000, 600, "Deportiva", false);


        Camioneta cam1 = new Camioneta("Toyota", "Hilux", 2023, 45000.0, 12000, 1.2, "4x4", 5);
        Camioneta cam2 = new Camioneta("Nissan", "Navara", 2022, 42000.0, 18000, 1.0, "4x2", 5);


        concesionario.agregarVehiculo(auto1);
        concesionario.agregarVehiculo(auto2);
        concesionario.agregarVehiculo(auto3);
        concesionario.agregarVehiculo(moto1);
        concesionario.agregarVehiculo(moto2);
        concesionario.agregarVehiculo(cam1);
        concesionario.agregarVehiculo(cam2);

        Cliente cliente1 = new Cliente("Carlos Mendoza", "11112222", "987654321", 60000.0);
        Cliente cliente2 = new Cliente("María López", "33334444", "912345678", 20000.0);
        Cliente cliente3 = new Cliente("Pedro Ramírez", "55556666", "976543210", 45000.0);

        concesionario.registrarCliente(cliente1);
        concesionario.registrarCliente(cliente2);
        concesionario.registrarCliente(cliente3);

        System.out.println("\nINVENTARIO INICIAL ");
        concesionario.mostrarInventario();

        System.out.println("\nAPLICANDO DESCUENTO A UN VEHÍCULO ESPECÍFICO");
        auto1.aplicarDescuento(8);

        System.out.println("\n APLICANDO DESCUENTO MASIVO A TODOS LOS AUTOS (6%) ");
        concesionario.aplicarDescuentoMasivo("AUTOMÓVIL", 6);

        System.out.println("\n REALIZAR DOS VENTAS EXITOSAS ");
        concesionario.realizarVenta("11112222", "BMW", "Serie 3");
        concesionario.realizarVenta("55556666", "Jeep", "Wrangler");

        System.out.println("\n INTENTAR UNA VENTA FALLIDA (vehículo ya vendido o sin presupuesto)");
        concesionario.realizarVenta("33334444", "BMW", "Serie 3");

        System.out.println("\n VEHÍCULOS DISPONIBLES ");
        concesionario.mostrarVehiculosDisponibles();

        System.out.println("\nCLIENTES REGISTRADOS ");
        concesionario.mostrarClientesRegistrados();

        System.out.println("\nREPORTE FINAL ");
        concesionario.generarReporte();

        System.out.println("\n PRUEBAS DE MÉTODOS ESPECÍFICOS ");
        System.out.println("¿El auto1 es compacto? " + auto1.esCompacto());
        System.out.println("¿La moto1 es de alta cilindrada? " + moto1.esAltaCilindrada());
        System.out.println("¿La camioneta1 es 4x4? es :" + cam1.esDobleTraccion());
        System.out.println("Antigüedad de auto2: " + auto2.calcularAntiguedad() + " años");
    }
}

