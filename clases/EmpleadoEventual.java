package clases;

public class EmpleadoEventual extends Empleado {

    private double honorariosHora;
    private String fechaFinContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        System.out.print("Pago por hora: ");
        honorariosHora = Double.parseDouble(sc.nextLine());

        System.out.print("Fecha final de contrato: ");
        fechaFinContrato = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        System.out.println("Pago/Hora: " + honorariosHora);
        System.out.println("Fin Contrato: " + fechaFinContrato);
    }
}

