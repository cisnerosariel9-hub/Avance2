package modelo;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String cedula;
    private String nombre;
    private String correo;
    private String telefono;
    private Membresia membresia;

    public Cliente(String cedula, String nombre, String correo, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }

    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }

    @Override
    public String toString() {
        String info = "Cliente: " + nombre + " (C.I: " + cedula + ")";
        if (membresia != null) {
            info += " | Plan: " + membresia.getTipoPlan() + " | Estado: " + (membresia.isEstado() ? "Activo" : "Inactivo");
        } else {
            info += " | Sin membresía registrada.";
        }
        return info;
    }

    private List<Asistencia> historialAsistencias = new ArrayList<>();

    public Membresia getMembresia() {
        return membresia;
    }

    public List<Asistencia> getHistorialAsistencias() {
        return historialAsistencias;
    }

    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
}