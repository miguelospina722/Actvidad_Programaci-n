package co.edu.umanizales;

import co.edu.umanizales.model.Vehicle;

import javax.swing.*;
import java.awt.*;

public class VehicleDemo extends JFrame {
    private JTextArea textArea;

    public VehicleDemo() {
        setTitle("Demostración de Vehículos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create text area with green text on black background
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        textArea.setForeground(new java.awt.Color(0, 255, 0)); // Bright green text
        textArea.setBackground(java.awt.Color.BLACK);
        textArea.setCaretColor(new java.awt.Color(0, 255, 0));
        
        // Add scroll pane
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Run the demo
        runDemo();
    }

    private void runDemo() {
        appendText("=== Demostración de Colores ===\n");
        appendText("Rojo: " + java.awt.Color.RED + "\n");
        appendText("Verde: " + java.awt.Color.GREEN + "\n");
        appendText("Azul: " + java.awt.Color.BLUE + "\n");

        appendText("\n=== Tipos de Vehículos ===\n");
        appendText(Vehicle.listVehicleTypes() + "\n");

        appendText("\n=== Creando vehículos ===\n");
        Vehicle car = new Vehicle("vehicle", java.awt.Color.RED);
        Vehicle bike = new Vehicle("motorcycle", java.awt.Color.GREEN);
        Vehicle scooter = new Vehicle("electric scooter", java.awt.Color.BLUE);
        
        Vehicle[] vehicles = {car, bike, scooter};
        
        appendText("\n=== Lista de vehículos creados ===\n");
        for (Vehicle vehicle : vehicles) {
            appendText(vehicle + "\n");
        }
    }

    private void appendText(String text) {
        textArea.append(text);
        System.out.print(text);
    }

    public static void main(String[] args) {
        // Open curl command in a separate command prompt
        try {
            String os = System.getProperty("os.name").toLowerCase();
            ProcessBuilder builder;
            if (os.contains("win")) {
                builder = new ProcessBuilder("cmd.exe", "/c", "start", "cmd", "/k", "curl parrot.live");
            } else {
                builder = new ProcessBuilder("x-terminal-emulator", "-e", "curl parrot.live");
            }
            builder.start();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Run the application
        SwingUtilities.invokeLater(() -> {
            VehicleDemo demo = new VehicleDemo();
            demo.setVisible(true);
        });
    }
}
