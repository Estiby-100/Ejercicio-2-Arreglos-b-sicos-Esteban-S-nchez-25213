/*
 * Clase: GestorReservas
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: Gestor de reservas de salones para eventos.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 23/08/2025
 * Última modificación: 23/08/2025
 */
public class GestorReservas {

    // Arreglos
    private Salon[] salones;
    private Reserva[] reservas;
    private Evento[] listaEspera;

    // Contadores
    private int countSalones;
    private int countReservas;
    private int countEspera;

    // Constructor
    public GestorReservas(int capacidadSalones, int capacidadReservas, int capacidadEspera) { //capacidades de los arreglos
        if (capacidadSalones <= 0) {
            capacidadSalones = 10;
        }
        if (capacidadReservas <= 0) {
            capacidadReservas = 50;
        }
        if (capacidadEspera <= 0) {
            capacidadEspera = 50;
        }

        this.salones = new Salon[capacidadSalones];
        this.reservas = new Reserva[capacidadReservas];
        this.listaEspera = new Evento[capacidadEspera];

        this.countSalones = 0;
        this.countReservas = 0;
        this.countEspera = 0;
    }

    // Agrega un salón si hay espacio y no se repite el número
    public boolean registrarSalon(Salon salon) {
        if (salon == null) {
            return false;
        }
        if (countSalones >= salones.length) {
            return false;
        }
        if (existeSalonConNumero(salon.getNumero())) {
            return false;
        }
        salones[countSalones] = salon;
        countSalones = countSalones + 1;
        return true;
    }

    // Intenta asignar un salón cumpliendo reglas; si no puede, manda a lista de espera
    public Reserva asignarSalon(Evento evento, int horas) {
        if (evento == null) {
            return null;
        }
        if (!evento.validarDeposito()) { // Regla 1: depósito
            agregarListaEspera(evento);
            return null;
        }

        Salon elegido = buscarSalonQueCumpleReglas(evento);
        if (elegido != null) {
            Reserva r = new Reserva(evento, elegido, horas);
            if (countReservas < reservas.length) {
                reservas[countReservas] = r;
                countReservas = countReservas + 1;
                return r;
            } else {
                agregarListaEspera(evento);
                return null;
            }
        } else {
            agregarListaEspera(evento);
            return null;
        }
    }

    // Asigna un número de salón específico (si cumple reglas)
    public Reserva asignarSalonEspecifico(Evento evento, int horas, int numeroSalon) {
        if (evento == null) {
            return null;
        }
        // Regla 1: depósito
        if (!evento.validarDeposito()) {
            agregarListaEspera(evento);
            return null;
        }

        // Buscar el salón por número
        Salon elegido = null;
        int i = 0;
        while (i < countSalones) {
            if (salones[i].getNumero() == numeroSalon) {
                elegido = salones[i];
                break;
            }
            i = i + 1;
        }
        if (elegido == null) {
            agregarListaEspera(evento);
            return null;
        }

        // Validar reglas para ese salón
        if (cumpleTipoSalon(evento, elegido) &&
            cumpleCapacidad(evento, elegido) &&
            !hayConflictoHorario(elegido, evento.getFecha(), evento.getHorario())) {

            if (countReservas < reservas.length) {
                Reserva r = new Reserva(evento, elegido, horas);
                reservas[countReservas] = r;
                countReservas = countReservas + 1;
                return r;
            } else {
                agregarListaEspera(evento);
                return null;
            }
        } else {
            agregarListaEspera(evento);
            return null;
        }
    }

    //Agrega un evento a la lista de espera (si hay espacio)
    public boolean agregarListaEspera(Evento evento) {
        if (evento == null) {
            return false;
        }
        if (countEspera >= listaEspera.length) {
            return false;
        }
        listaEspera[countEspera] = evento;
        countEspera = countEspera + 1;
        return true;
    }

    // Devuelve el total de ingresos por reservas confirmadas
    public double calcularIngresos() {
        double total = 0.0;
        int i = 0;
        while (i < countReservas) {
            total = total + reservas[i].getCostoTotal();
            i = i + 1;
        }
        return total;
    }

    public Salon[] getSalones() {
        return salones;
    }

    public int getCountSalones() {
        return countSalones;
    }

    public Reserva[] getReservas() {
        return reservas;
    }

    public int getCountReservas() {
        return countReservas;
    }

    public Evento[] getListaEspera() {
        return listaEspera;
    }

    public int getCountEspera() {
        return countEspera;
    }

    // Verifica que no exista un salón con el mismo número
    private boolean existeSalonConNumero(int numero) {
        int i = 0;
        while (i < countSalones) {
            if (salones[i].getNumero() == numero) {
                return true;
            }
            i = i + 1;
        }
        return false;
    }

    // Busca el primer salón que cumpla todas las reglas
    private Salon buscarSalonQueCumpleReglas(Evento evento) {
        int i = 0;
        while (i < countSalones) {
            Salon s = salones[i];
            if (cumpleTipoSalon(evento, s) &&
                cumpleCapacidad(evento, s) &&
                !hayConflictoHorario(s, evento.getFecha(), evento.getHorario())) {
                return s;
            }
            i = i + 1;
        }
        return null;
    }

    // Regla 2: restricción por tipo de salón
    // Pequeño/Mediano =cualquier evento
    // Grande =solo VIP
    private boolean cumpleTipoSalon(Evento evento, Salon salon) {
        String tipoSalon = salon.getTipo();
        String tipoEvento = evento.getTipoEvento();

        if (tipoSalon == null) {
            return false;
        }

        if (tipoSalon.equals("Pequeño") || tipoSalon.equals("Mediano")) {
            return true;
        }

        if (tipoSalon.equals("Grande")) {
            if (tipoEvento != null && tipoEvento.equals("VIP")) {
                return true;
            } else {
                return false;
            }
        }

        return false;
    }

    // Regla 3: capacidad
    private boolean cumpleCapacidad(Evento evento, Salon salon) {
        if (evento.getAsistentes() <= salon.getCapacidad()) {
            return true;
        } else {
            return false;
        }
    }

    // Regla 4: no doble reserva mismo salón y misma fecha y horario
    private boolean hayConflictoHorario(Salon salon, String fecha, String horario) {
        int i = 0;
        while (i < countReservas) {
            Reserva r = reservas[i];

            boolean mismoSalon = r.getSalon().getNumero() == salon.getNumero();

            boolean mismaFecha = false;
            boolean mismoHorario = false;

            if (r.getEvento().getFecha() != null && fecha != null) {
                if (r.getEvento().getFecha().equals(fecha)) {
                    mismaFecha = true;
                }
            }

            if (r.getEvento().getHorario() != null && horario != null) {
                if (r.getEvento().getHorario().equals(horario)) {
                    mismoHorario = true;
                }
            }

            if (mismoSalon && mismaFecha && mismoHorario) {
                return true; // hay coincidencia con otra reserva
            }

            i = i + 1;
        }
        return false; // no hay coincidencia con ninguna reserva
    }
}
