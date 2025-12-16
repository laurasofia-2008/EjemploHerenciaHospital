package clases;

public class EmpleadoPlanilla extends Empleado {

    protected double salarioMensual;
    protected double porcentajeExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        System.out.print("Salario mensual: ");
        salarioMensual = Double.parseDouble(sc.nextLine());

        System.out.print("Porcentaje por hora extra: ");
        porcentajeExtra = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        System.out.println("Salario Mensual: " + salarioMensual);
        System.out.println("Porcentaje Extra: " + porcentajeExtra);
    }
}

