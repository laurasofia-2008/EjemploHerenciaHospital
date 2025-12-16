package clases;

public class Empleado extends Persona {

    protected String codigoEmpleado;
    protected int horasExtras;
    protected String fechaIngreso;
    protected String area;
    protected String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        System.out.print("Código de empleado: ");
        codigoEmpleado = sc.nextLine();

        System.out.print("Horas extras: ");
        horasExtras = Integer.parseInt(sc.nextLine());

        System.out.print("Fecha de ingreso: ");
        fechaIngreso = sc.nextLine();

        System.out.print("Área: ");
        area = sc.nextLine();

        System.out.print("Cargo: ");
        cargo = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        System.out.println("Código Empleado: " + codigoEmpleado);
        System.out.println("Horas Extras: " + horasExtras);
        System.out.println("Fecha Ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }
}

