package clases;

import java.util.ArrayList;

public class Paciente extends Persona {

    private String historiaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> alergias = new ArrayList<>();

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        System.out.print("Ingrese número de historia clínica: ");
        historiaClinica = sc.nextLine();

        System.out.print("Ingrese sexo: ");
        sexo = sc.nextLine();

        System.out.print("Ingrese grupo sanguíneo: ");
        grupoSanguineo = sc.nextLine();

        System.out.print("¿Es alérgico a medicamentos? (s/n): ");
        String resp = sc.nextLine();

        while (resp.equalsIgnoreCase("s")) {
            System.out.print("Ingrese medicamento: ");
            alergias.add(sc.nextLine());
            System.out.print("¿Otro medicamento? (s/n): ");
            resp = sc.nextLine();
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        System.out.println("Historia Clínica: " + historiaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo Sanguíneo: " + grupoSanguineo);

        if (!alergias.isEmpty()) {
            System.out.println("Alergias:");
            for (String m : alergias) {
                System.out.println("- " + m);
            }
        }
    }
}

