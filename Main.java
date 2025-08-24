/*
 * Clase: Main
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: Punto de entrada. Carga 4 salones iniciales
 * (1,2,3,4) y permite reservar
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 23/08/2025
 * Última modificación: 23/08/2025
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear el gestor con capacidades para arreglos
        GestorReservas gestor = new GestorReservas(20, 100, 100);

        // Precargar 4 salones disponibles (1,2,3,4)
        cargarSalonesIniciales(gestor);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Elige una opción: ");

            if (opcion == 1) {
                crearSolicitudReserva(gestor, sc);               // Nueva solicitud de reserva
            } else if (opcion == 2) {
                mostrarReservas(gestor);                         // Mostrar reservas
            } else if (opcion == 3) {
                mostrarListaEspera(gestor);                      // Mostrar lista de espera
            } else if (opcion == 4) {
                double total = gestor.calcularIngresos();        // Ingresos
                System.out.println("Ingresos totales: Q" + total);
            } else if (opcion == 5) {
                System.out.println("Saliendo del sistema. ¡Gracias!");
            } else {
                System.out.println("Opción inválida.");
            }

            System.out.println();
        } while (opcion != 5);

        sc.close();
    }

   //menu

    private static void mostrarMenu() {
        System.out.println("1) Nueva solicitud de reserva");
        System.out.println("2) Mostrar reservas confirmadas");
        System.out.println("3) Mostrar lista de espera");
        System.out.println("4) Calcular ingresos");
        System.out.println("5) Salir");
        
    }

    
    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        int valor = sc.nextInt();
        sc.nextLine(); // ayuda a limpiar el salto de línea
        return valor;
    }

    private static double leerDouble(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        double valor = sc.nextDouble();
        sc.nextLine(); 
        return valor;
    }

    private static boolean leerBooleanSiNo(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        String txt = sc.nextLine().trim().toLowerCase();
        if (txt.equals("si")) {
            return true;
        } else {
            return false;
        }
    }


    private static void cargarSalonesIniciales(GestorReservas gestor) {
        // 4 salones mínimos (números 1,2,3,4)
        gestor.registrarSalon(new Salon(1, 20, 100.0, "Pequeño"));
        gestor.registrarSalon(new Salon(2, 50, 200.0, "Mediano"));
        gestor.registrarSalon(new Salon(3, 100, 350.0, "Mediano"));
        gestor.registrarSalon(new Salon(4, 200, 500.0, "Grande"));

        System.out.println("Se cargaron 4 salones iniciales: 1, 2, 3 y 4.");
    }

    //crear solicitud reserva

    private static void crearSolicitudReserva(GestorReservas gestor, Scanner sc) {
        System.out.println("---- Nueva solicitud de reserva ----");

        System.out.print("Nombre del evento: ");
        String nombreEvento = sc.nextLine();

        System.out.print("Tipo de evento (Normal/VIP): ");
        String tipoEvento = sc.nextLine();

        System.out.print("Fecha (ej. 2025-08-17): ");
        String fecha = sc.nextLine();

        System.out.print("Horario (ej. 15:00-18:00): ");
        String horario = sc.nextLine();

        System.out.print("Encargado: ");
        String encargado = sc.nextLine();

        int asistentes = leerEntero(sc, "Número de asistentes: ");
        boolean deposito = leerBooleanSiNo(sc, "¿Depósito pagado? (si/no): ");
        int horas = leerEntero(sc, "¿Cuántas horas?: ");

        Evento evento = new Evento(nombreEvento, tipoEvento, fecha, horario, encargado, asistentes, deposito);

       
        // Asignación especifica o automatica
        
        System.out.print("¿Quieres elegir un salón específico? (si/no): ");
        String elegir = sc.nextLine().trim().toLowerCase();

        Reserva r;
        if (elegir.equals("si")) {
            int numeroSalon = leerEntero(sc, "Número de salón (1,2,3,4 o cualquier otro existente): ");
            r = gestor.asignarSalonEspecifico(evento, horas, numeroSalon);  // ESPECÍFICO
        } else {
            r = gestor.asignarSalon(evento, horas);                         // AUTOMÁTICO
        }

        if (r != null) {
            System.out.println("Reserva CONFIRMADA.");
            System.out.println("Evento: " + r.getEvento().getNombreEvento());
            System.out.println("Salón: " + r.getSalon().getNumero() + " (" + r.getSalon().getTipo() + ")");
            System.out.println("Fecha: " + r.getEvento().getFecha() + "  Horario: " + r.getEvento().getHorario());
            System.out.println("Horas: " + r.getHoras() + "  Costo total: Q" + r.getCostoTotal());
        } else {
            System.out.println("No se pudo asignar salón (reglas o conflicto). El evento fue a la LISTA DE ESPERA.");
        }
    }

    //Muestra Listados 

    private static void mostrarReservas(GestorReservas gestor) {
        System.out.println("---- Reservas confirmadas ----");

        if (gestor.getCountReservas() == 0) {
            System.out.println("No hay reservas confirmadas.");
            return;
        }

        int i = 0;
        while (i < gestor.getCountReservas()) {
            Reserva r = gestor.getReservas()[i];
            System.out.println("--------------------------------");
            System.out.println("Evento: " + r.getEvento().getNombreEvento());
            System.out.println("Tipo: " + r.getEvento().getTipoEvento());
            System.out.println("Salón: " + r.getSalon().getNumero() + " (" + r.getSalon().getTipo() + ")");
            System.out.println("Fecha: " + r.getEvento().getFecha());
            System.out.println("Horario: " + r.getEvento().getHorario());
            System.out.println("Horas: " + r.getHoras());
            System.out.println("Costo total: Q" + r.getCostoTotal());
            i = i + 1;
        }
    }

    private static void mostrarListaEspera(GestorReservas gestor) {
        System.out.println("---- Lista de espera ----");

        if (gestor.getCountEspera() == 0) {
            System.out.println("No hay eventos en lista de espera.");
            return;
        }

        int i = 0;
        while (i < gestor.getCountEspera()) {
            Evento e = gestor.getListaEspera()[i];
            System.out.println("--------------------------------");
            System.out.println("Evento: " + e.getNombreEvento());
            System.out.println("Tipo: " + e.getTipoEvento());
            System.out.println("Fecha: " + e.getFecha());
            System.out.println("Horario: " + e.getHorario());
            System.out.println("Encargado: " + e.getEncargado());
            System.out.println("Asistentes: " + e.getAsistentes());
            System.out.println("Depósito pagado: " + (e.isDepositoPagado() ? "Sí" : "No"));
            i = i + 1;
        }
    }
}
