package clases;

import java.util.Scanner;

public class Persona {

    protected String dni;
    protected String nombre;
    protected String apellido;
    protected String fechaNacimiento;
    protected String direccion;
    protected String ciudad;

    protected Scanner sc = new Scanner(System.in);

    public void registrarDatos() {
        System.out.print("Ingrese DNI: ");
        dni = sc.nextLine();

        System.out.print("Ingrese nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese apellido: ");
        apellido = sc.nextLine();

        System.out.print("Ingrese fecha de nacimiento: ");
        fechaNacimiento = sc.nextLine();

        System.out.print("Ingrese dirección: ");
        direccion = sc.nextLine();

        System.out.print("Ingrese ciudad: ");
        ciudad = sc.nextLine();
    }

    public void imprimirDatosPersona(String datos) {
        datos += "DNI: " + dni + "\n";
        datos += "Nombre: " + nombre + "\n";
        datos += "Apellido: " + apellido + "\n";
        datos += "Fecha Nacimiento: " + fechaNacimiento + "\n";
        datos += "Dirección: " + direccion + "\n";
        datos += "Ciudad: " + ciudad + "\n";
        System.out.println(datos);
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }
}
