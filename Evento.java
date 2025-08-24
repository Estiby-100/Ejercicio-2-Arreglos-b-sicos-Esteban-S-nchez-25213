/*
 * Clase: Main
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: Representa un evento con sus detalles y métodos para gestionar su información.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 23/08/2025
 * Última modificación: 23/08/2025
 */
public class Evento {

    // Atributos
    private String nombreEvento;     // Nombre del evento
    private String tipoEvento;       // Puede ser "Normal" o "VIP"
    private String fecha;            // Fecha del evento
    private String horario;          // Horario del evento
    private String encargado;        // Persona responsable
    private int asistentes;          // Número de personas que asistirán
    private boolean depositoPagado;  // true = sí pagó, false = no pagó

    // Constructor
    public Evento(String nombreEvento, String tipoEvento, String fecha, String horario, 
                  String encargado, int asistentes, boolean depositoPagado) {
        this.nombreEvento = nombreEvento;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horario = horario;
        this.encargado = encargado;

        if (asistentes >= 0) {
            this.asistentes = asistentes;
        } else {
            this.asistentes = 0; // si ponen negativo, lo dejamos en 0
        }

        this.depositoPagado = depositoPagado;
    }

    // Getters y Setters 

    public String getNombreEvento() {
        return nombreEvento;
    }

    public void setNombreEvento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getEncargado() {
        return encargado;
    }

    public void setEncargado(String encargado) {
        this.encargado = encargado;
    }

    public int getAsistentes() {
        return asistentes;
    }

    public void setAsistentes(int asistentes) {
        if (asistentes >= 0) {
            this.asistentes = asistentes;
        }
    }

    public boolean isDepositoPagado() {
        return depositoPagado;
    }

    public void setDepositoPagado(boolean depositoPagado) {
        this.depositoPagado = depositoPagado;
    }

    //valida si el evento ya pagó depósito
    public boolean validarDeposito() {
        return depositoPagado;
    }
}
