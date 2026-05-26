package interfaz;
import modelo.Asistencia;
import modelo.Cliente;
import negocio.GestorGimnasio;
import negocio.GestorProducto;

import java.util.Scanner;

public class ConsolaGym {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorGimnasio gestor = new GestorGimnasio();
        GestorProducto gestorProductos = new GestorProducto();

        gestorProductos.registrarNuevoProducto("P01", "Monster", 3.25, 10);
        gestorProductos.registrarNuevoProducto("P02", "Proteína Whey (Scoop)", 3.00, 15);

        int opcion = 0;
        int opcion1 = 0;
        int opcion2 = 0;
        int opcion3 = 0;

        System.out.println("\n-----Bienvenido al Sistema de APOLO Fitness Center-----");

        while (opcion != 5) {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1. Administrar Clientes");
            System.out.println("2. Administrar Productos");
            System.out.println("3. Estados del Cliente");
            System.out.println("4. Registrar Asistencia");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    opcion1 = 0;
                    while (opcion1 != 4) {
                        System.out.println("\n----- MENÚ Clientes -----");
                        System.out.println("1. Registrar nuevo cliente");
                        System.out.println("2. Asignar membresía a cliente");
                        System.out.println("3. Ver todos los clientes");
                        System.out.println("4. Salir al menú principal");
                        System.out.print("Elija una opción: ");
                        opcion1 = scanner.nextInt();
                        scanner.nextLine();
                        switch (opcion1) {
                            case 1:
                                System.out.print("Cédula: ");
                                String cedula = scanner.nextLine();
                                System.out.print("Nombre: ");
                                String nombre = scanner.nextLine();
                                System.out.print("Correo: ");
                                String correo = scanner.nextLine();
                                System.out.print("Teléfono: ");
                                String telefono = scanner.nextLine();
                                gestor.registrarCliente(cedula, nombre, correo, telefono);
                                break;
                            case 2:
                                System.out.print("Ingrese la cédula del cliente: ");
                                String cedBuscada = scanner.nextLine();
                                System.out.print("Tipo de Plan (Ej. Mensual, Anual): ");
                                String plan = scanner.nextLine();
                                System.out.print("Fecha Inicio (DD/MM/AAAA): ");
                                String inicio = scanner.nextLine();
                                System.out.print("Fecha Fin (DD/MM/AAAA): ");
                                String fin = scanner.nextLine();
                                gestor.registrarMembresia(cedBuscada, plan, inicio, fin);
                                break;
                            case 3:
                                gestor.mostrarClientes();
                                break;
                            case 4:
                                System.out.println("Regresando al menú principal...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    }
                    break;

                case 2:
                    opcion2 = 0;
                    while (opcion2 != 4) {
                        System.out.println("\n----- MENÚ Productos -----");
                        System.out.println("1. Registrar Venta");
                        System.out.println("2. Registrar Ingreso de Stock");
                        System.out.println("3. Ver Stock Completo");
                        System.out.println("4. Salir al menú principal");
                        System.out.print("Elija una opción: ");
                        opcion2 = scanner.nextInt();
                        scanner.nextLine();
                        switch (opcion2) {
                            case 1:
                                System.out.print("Ingrese código del producto: ");
                                String codVenta = scanner.nextLine();
                                System.out.print("Cantidad a vender: ");
                                int cantVenta = scanner.nextInt();
                                scanner.nextLine();
                                gestorProductos.registrarVenta(codVenta, cantVenta);
                                break;
                            case 2:
                                System.out.print("Ingrese código del producto: ");
                                String codIngreso = scanner.nextLine();
                                System.out.print("Cantidad que ingresa: ");
                                int cantIngreso = scanner.nextInt();
                                scanner.nextLine();
                                gestorProductos.registrarIngreso(codIngreso, cantIngreso);
                                break;
                            case 3:
                                gestorProductos.mostrarInventario();
                                break;
                            case 4:
                                System.out.println("Regresando al menú principal...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese la cédula del cliente a consultar: ");
                    String cedulaConsulta = scanner.nextLine();

                    Cliente cliente = gestor.buscarClientePorCedula(cedulaConsulta);

                    if (cliente == null) {
                        System.out.println("Error: No se encontró ningún cliente con esa cédula.");
                        break;
                    }

                    opcion3 = 0;
                    while (opcion3 != 5) {
                        System.out.println("\n=== ESTADO DEL CLIENTE: " + cliente.getNombre().toUpperCase() + " ===");
                        System.out.println("1. Ver historial de asistencias");
                        System.out.println("2. Consultar si la membresía está activa");
                        System.out.println("3. Ver tipo de membresía (Mensual / Anual)");
                        System.out.println("4. Ver información de contacto");
                        System.out.println("5. Regresar al menú principal");
                        System.out.print("Elija una opción: ");
                        opcion3 = scanner.nextInt();
                        scanner.nextLine();
                        switch (opcion3) {
                            case 1:
                                System.out.println("\n--- ASISTENCIAS ---");
                                if (cliente.getHistorialAsistencias().isEmpty()) {
                                    System.out.println("El cliente aún no tiene asistencias registradas.");
                                } else {
                                    for (Asistencia a : cliente.getHistorialAsistencias()) {
                                        System.out.println("Fecha: " + a.getFecha() + " | Hora: " + a.getHora());
                                    }
                                }
                                break;
                            case 2:
                                System.out.println("\n--- ESTADO DE MEMBRESÍA ---");
                                if (cliente.getMembresia() != null) {
                                    if (cliente.getMembresia().isEstado()) {
                                        System.out.println("La membresía se encuentra: ACTIVA.");
                                    } else {
                                        System.out.println("La membresía se encuentra: INACTIVA (Vencida).");
                                    }
                                } else {
                                    System.out.println("El cliente no tiene ninguna membresía registrada.");
                                }
                                break;
                            case 3:
                                System.out.println("\n--- TIPO DE MEMBRESÍA ---");
                                if (cliente.getMembresia() != null) {
                                    System.out.println("Plan actual: " + cliente.getMembresia().getTipoPlan().toUpperCase());
                                } else {
                                    System.out.println("El cliente no tiene ninguna membresía registrada.");
                                }
                                break;
                            case 4:
                                System.out.println("\n--- DATOS DE CONTACTO ---");
                                System.out.println("Correo: " + cliente.getCorreo());
                                System.out.println("Teléfono: " + cliente.getTelefono());
                                break;
                            case 5:
                                System.out.println("Regresando al menú principal...");
                                break;
                            default:
                                System.out.println("Opción no válida. Intente de nuevo.");
                                break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- REGISTRO DE ASISTENCIA ---");
                    System.out.print("Ingrese la cédula del cliente: ");
                    String cedulaAsistencia = scanner.nextLine();

                    Cliente clienteAsistencia = gestor.buscarClientePorCedula(cedulaAsistencia);

                    if (clienteAsistencia != null) {
                        boolean tieneAcceso = false;
                        if (clienteAsistencia.getMembresia() != null && clienteAsistencia.getMembresia().isEstado()) {
                            tieneAcceso = true;
                        }

                        System.out.print("Ingrese la fecha (DD/MM/AAAA): ");
                        String fechaAsis = scanner.nextLine();
                        System.out.print("Ingrese la hora (HH:MM): ");
                        String horaAsis = scanner.nextLine();

                        Asistencia nuevaAsistencia = new Asistencia(fechaAsis, horaAsis, tieneAcceso);

                        nuevaAsistencia.registrarEntrada();

                        if (tieneAcceso) {
                            clienteAsistencia.getHistorialAsistencias().add(nuevaAsistencia);
                        }
                    } else {
                        System.out.println("Error: No se encontró ningún cliente con esa cédula.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción del menú principal no válida.");
                    break;
            }
        }
        scanner.close();
    }
}