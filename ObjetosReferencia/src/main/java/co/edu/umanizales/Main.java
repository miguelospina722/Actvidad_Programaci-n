package co.edu.umanizales;

import co.edu.umanizales.model.Vehicle;
import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Demostración de Colores ===");
        System.out.println(Color.RED);
        System.out.println(Color.GREEN);
        System.out.println(Color.BLUE);
        
        System.out.println("\n=== Tipos de Vehículos ===");
        Vehicle.listVehicleTypes();
        
        System.out.println("\n=== Creando vehículos ===");
        Vehicle car = new Vehicle("vehicle", Color.RED);
        Vehicle bike = new Vehicle("motorcycle", Color.GREEN);
        Vehicle scooter = new Vehicle("electric scooter", Color.BLUE);
        
        Vehicle[] vehicles = {car, bike, scooter};
        
        System.out.println("\n=== Lista de vehículos creados ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }
}
