package modelo;

public class Membresia {
    private String tipoPlan;
    private String fechaInicio;
    private String fechaFin;
    private boolean estado;

    public Membresia(String tipoPlan, String fechaInicio, String fechaFin, boolean estado) {
        this.tipoPlan = tipoPlan;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public String getTipoPlan() { return tipoPlan; }
    public boolean isEstado() { return estado; }
}