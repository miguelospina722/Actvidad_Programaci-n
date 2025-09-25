package co.edu.umanizales.model;

import java.awt.Color;

public class Vehicle {
    private static final String[] VEHICLE_TYPES = {"vehicle", "motorcycle", "electric scooter"};
    
    private String type;
    private Color color;
    
    public Vehicle(String type, Color color) {
        this.type = type;
        this.color = color;
    }
    
    public static String listVehicleTypes() {
        StringBuilder sb = new StringBuilder("Tipos de vehículos disponibles:\n");
        for (String type : VEHICLE_TYPES) {
            sb.append("- ").append(type).append("\n");
        }
        return sb.toString();
    }
    
    // Getters y setters
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public Color getColor() {
        return color;
    }
    
    public void setColor(Color color) {
        this.color = color;
    }
    
    @Override
    public String toString() {
        return "Vehicle{" +
                "type='" + type + '\'' +
                ", color=" + color +
                '}';
    }
}
