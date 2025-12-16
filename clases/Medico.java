package clases;

public class Medico extends EmpleadoPlanilla {

    private String especialidad;
    private String consultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        System.out.print("Especialidad: ");
        especialidad = sc.nextLine();

        System.out.print("Núm consultorio: ");
        consultorio = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + consultorio);
    }

    public String getConsultorio() {
        return consultorio;
    }
}

