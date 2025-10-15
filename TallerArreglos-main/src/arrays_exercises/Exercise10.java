package arrays_exercises;

import model.Student;
import utils.Utility;
import javax.swing.*;

public class Exercise10 {
    private static final int MAX_STUDENTS = 50;
    private static final int MALE = 1;
    private static final int FEMALE = 2;
    private static final int YES = 1;
    private static final int NO = 2;

    public static void execute() {
        int n = Utility.readIntInRange("Ingrese la cantidad de estudiantes (máximo 50):", 1, MAX_STUDENTS);
        Student[] students = new Student[n];
        

        for (int i = 0; i < n; i++) {
            JOptionPane.showMessageDialog(null, "Datos del estudiante #" + (i + 1));
            
            String id = JOptionPane.showInputDialog("Ingrese la cédula del estudiante:");
            int gender = Utility.readIntInRange("Ingrese el sexo (1 - Masculino, 2 - Femenino):", 1, 2);
            int works = Utility.readIntInRange("¿El estudiante trabaja? (1 - Sí, 2 - No):", 1, 2);
            double salary = 0;
            
            if (works == YES) {
                salary = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el sueldo del estudiante:"));
            }
            
            students[i] = new Student(id, (byte)gender, salary, works == YES);
        }
        

        String report = generateReport(students);
        

        JTextArea textArea = new JTextArea(report, 20, 50);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        JOptionPane.showMessageDialog(null, scrollPane, "Resultados de la encuesta", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static String generateReport(Student[] students) {
        int totalStudents = students.length;
        int maleCount = 0;
        int femaleCount = 0;
        int workingMales = 0;
        int workingFemales = 0;
        double maleSalarySum = 0;
        double femaleSalarySum = 0;
        

        for (Student student : students) {
            if (student.getGender() == MALE) {
                maleCount++;
                if (student.isWork()) {
                    workingMales++;
                    maleSalarySum += student.getSalary();
                }
            } else {
                femaleCount++;
                if (student.isWork()) {
                    workingFemales++;
                    femaleSalarySum += student.getSalary();
                }
            }
        }
        

        double malePercentage = Utility.calculatePercentage(maleCount, totalStudents);
        double femalePercentage = Utility.calculatePercentage(femaleCount, totalStudents);
        
        double workingMalesPercentage = maleCount > 0 ? 
            Utility.calculatePercentage(workingMales, maleCount) : 0;
        double workingFemalesPercentage = femaleCount > 0 ? 
            Utility.calculatePercentage(workingFemales, femaleCount) : 0;
            
        double avgMaleSalary = workingMales > 0 ? maleSalarySum / workingMales : 0;
        double avgFemaleSalary = workingFemales > 0 ? femaleSalarySum / workingFemales : 0;
        

        StringBuilder report = new StringBuilder();
        report.append("=== RESULTADOS DE LA ENCUESTA ===\n\n");
        report.append(String.format("Total de estudiantes encuestados: %d%n%n", totalStudents));
        
        report.append("Distribución por género:\n");
        report.append(String.format("- Hombres: %.2f%% (%d estudiantes)%n", malePercentage, maleCount));
        report.append(String.format("- Mujeres: %.2f%% (%d estudiantes)%n%n", femalePercentage, femaleCount));
        
        report.append("Porcentaje de estudiantes que trabajan por género:\n");
        report.append(String.format("- Hombres que trabajan: %.2f%% (%d de %d)%n", 
            workingMalesPercentage, workingMales, maleCount));
        report.append(String.format("- Mujeres que trabajan: %.2f%% (%d de %d)%n%n", 
            workingFemalesPercentage, workingFemales, femaleCount));
            
        report.append("Sueldo promedio de los que trabajan:\n");
        report.append(String.format("- Hombres: $%,.2f%n", avgMaleSalary));
        report.append(String.format("- Mujeres: $%,.2f%n", avgFemaleSalary));
        
        return report.toString();
    }
}
