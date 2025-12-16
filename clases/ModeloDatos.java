package clases;

import java.util.*;

public class ModeloDatos {

    private HashMap<String, Paciente> pacientes = new HashMap<>();
    private HashMap<String, EmpleadoEventual> empleadosEventuales = new HashMap<>();
    private HashMap<String, EmpleadoPlanilla> empleadosPlanilla = new HashMap<>();
    private HashMap<String, Medico> medicos = new HashMap<>();
    private ArrayList<CitaMedica> citas = new ArrayList<>();

    public void registrarPaciente(Paciente p) {
        pacientes.put(p.getDni(), p);
    }

    public void registrarEmpleadoEventual(EmpleadoEventual e) {
        empleadosEventuales.put(e.getDni(), e);
    }

    public void registrarEmpleadoPlanilla(EmpleadoPlanilla e) {
        empleadosPlanilla.put(e.getDni(), e);
    }

    public void registrarMedico(Medico m) {
        medicos.put(m.getDni(), m);
    }

    public Paciente buscarPaciente(String dni) {
        return pacientes.get(dni);
    }

    public Medico buscarMedicoPorNombre(String nombre) {
        for (Medico m : medicos.values()) {
            if (m.getNombre().equalsIgnoreCase(nombre)) {
                return m;
            }
        }
        return null;
    }

    public void registrarCita(CitaMedica c) {
        citas.add(c);
    }

    public void imprimirCitas() {
        for (CitaMedica c : citas) {
            c.imprimirCita();
        }
    }
}

