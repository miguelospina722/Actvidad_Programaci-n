package co.edu.umanizales.model;

public class Color {
    private int code;
    private String description;

    // Private constructor to prevent direct instantiation
    private Color(int code, String description) {
        this.code = code;
        this.description = description;
    }

    // Public instances
    public static final Color RED = new Color(1, "rojo");
    public static final Color GREEN = new Color(2, "verde");
    public static final Color BLUE = new Color(3, "azul");

    // Getters
    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Color{" +
                "code=" + code +
                ", description='" + description + '\'' +
                '}';
    }

}
