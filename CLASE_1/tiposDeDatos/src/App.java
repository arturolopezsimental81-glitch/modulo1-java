import java.util.Scanner;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        
        //Declarar variables
        int edad;
        float promedios;
        double salario;
        char sexo;
        boolean estado;
        String nombre;



        //entrada de datos consola
        //Scanner entrada = new Scanner(System.in);

        //System.out.println("Ingrese nombre de estudiante: ");
        //nombre = entrada.nextLine();
        //System.out.println("Ingrese promedio: ");
        //promedios = entrada.nextFloat();
        //System.out.println("Ingrese salario:");
        //salario = entrada.nextDouble();
        //System.out.println("Ingrese edad: ");
        //edad = entrada.nextInt();
        //System.out.println("Ingrese sexo: ");
        //sexo = entrada.next().charAt(0);
        //System.out.println("Ingrese estado: ");
        //estado = entrada.nextBoolean();


        //salida de datos consola
        //System.out.println("Nombre: " + nombre + "\nPromedio: " + promedios + "\nSalario: " + salario + "\nEdad: " + edad + "\nSexo: " + sexo + "\nEstado: " + estado);

        //entrada de datos ventana emergente

        nombre = JOptionPane.showInputDialog("Ingrese nombre de estudiante: "); 
        promedios = Integer.parseInt(JOptionPane.showInputDialog("Ingrese promedio: "));
        salario = Double.parseDouble(JOptionPane.showInputDialog("Ingrese salario: "));
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese edad: "));
        sexo = JOptionPane.showInputDialog("Ingrese sexo: ").charAt(0);
        estado = Boolean.parseBoolean(JOptionPane.showInputDialog("Ingrese estado: "));

        //salida de datos ventana emergente
        JOptionPane.showMessageDialog(null, "Nombre: " + nombre + "\nPromedio: " + promedios + "\nSalario: " + salario + "\nEdad: " + edad + "\nSexo: " + sexo + "\nEstado: " + estado);

    }
}
