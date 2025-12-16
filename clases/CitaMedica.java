package clases;

public class CitaMedica {

    private String fecha;
    private String hora;
    private Paciente paciente;
    private Medico medico;

    public CitaMedica(String fecha, String hora, Paciente paciente, Medico medico) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.medico = medico;
    }

    public void imprimirCita() {
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Paciente: " + paciente.getNombre());
        System.out.println("Médico: " + medico.getNombre());
        System.out.println("Consultorio: " + medico.getConsultorio());
    }
}

