package clases;

import java.util.Scanner;

public class Procesos {

    private ModeloDatos modelo = new ModeloDatos();
    private Scanner sc = new Scanner(System.in);

    public Procesos() {
        menu();
    }

    private void menu() {
        int op;
        do {
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Registrar Médico");
            System.out.println("3. Registrar Cita");
            System.out.println("4. Imprimir Citas");
            System.out.println("0. Salir");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> registrarPaciente();
                case 2 -> registrarMedico();
                case 3 -> registrarCita();
                case 4 -> modelo.imprimirCitas();
            }
        } while (op != 0);
    }

    private void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos();
        modelo.registrarPaciente(p);
    }

    private void registrarMedico() {
        Medico m = new Medico();
        m.registrarDatos();
        modelo.registrarMedico(m);
    }

    private void registrarCita() {
        System.out.print("DNI del paciente: ");
        Paciente p = modelo.buscarPaciente(sc.nextLine());

        System.out.print("Nombre del médico: ");
        Medico m = modelo.buscarMedicoPorNombre(sc.nextLine());

        System.out.print("Fecha: ");
        String fecha = sc.nextLine();

        System.out.print("Hora: ");
        String hora = sc.nextLine();

        CitaMedica c = new CitaMedica(fecha, hora, p, m);
        modelo.registrarCita(c);
    }
}

