package negocio;

import modelo.Cliente;
import modelo.Membresia;
import java.util.ArrayList;
import java.util.List;

public class GestorGimnasio {
    private List<Cliente> listaClientes;

    public GestorGimnasio() {
        this.listaClientes = new ArrayList<>();
    }

    public void registrarCliente(String cedula, String nombre, String correo, String telefono) {
        Cliente nuevoCliente = new Cliente(cedula, nombre, correo, telefono);
        listaClientes.add(nuevoCliente);
        System.out.println(" Cliente registrado con éxito.");
    }

    public void registrarMembresia(String cedula, String tipoPlan, String fechaInicio, String fechaFin) {
        for (Cliente c : listaClientes) {
            if (c.getCedula().equals(cedula)) {
                Membresia m = new Membresia(tipoPlan, fechaInicio, fechaFin, true);
                c.setMembresia(m);
                System.out.println(" Membresía asignada con éxito al cliente " + c.getNombre());
                return;
            }
        }
        System.out.println(" Error: Cliente no encontrado.");
    }

    public void mostrarClientes() {
        System.out.println("\n----- LISTA DE CLIENTES -----");
        if (listaClientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            for (Cliente c : listaClientes) {
                System.out.println(c.toString());
            }
        }
    }

    public Cliente buscarClientePorCedula(String cedula) {
        for (Cliente c : listaClientes) {
            if (c.getCedula().trim().equals(cedula.trim())) {
                return c;
            }
        }
        return null;
    }
}