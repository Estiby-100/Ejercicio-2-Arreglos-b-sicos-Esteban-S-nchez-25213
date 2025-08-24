/*
 * Clase: Main
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción: Representa una reserva de un evento en un salón específico, con cálculo de costos.
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 23/08/2025
 * Última modificación: 23/08/2025
 */
public class Reserva {

    // Atributos
    private Evento evento;        // Evento asociado
    private Salon salon;          // Salón asignado al evento
    private int horas;            // Horas reservadas
    private double costoTotal;    // Costo calculado de la reserva

    // Constructor
    public Reserva(Evento evento, Salon salon, int horas) {
        this.evento = evento;
        this.salon = salon;

        if (horas > 0) {
            this.horas = horas;
        } else {
            this.horas = 1; // por defecto 1 hora si se pasa un número inválido
        }

        // Calcula el costo automáticamente
        this.costoTotal = calcularCosto();
    }

    // Getters y Setters

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public Salon getSalon() {
        return salon;
    }

    public void setSalon(Salon salon) {
        this.salon = salon;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        if (horas > 0) {
            this.horas = horas;
            this.costoTotal = calcularCosto(); // recalcula
        }
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    // Calcula el costo en base a las horas y al costo por hora del salón
    public double calcularCosto() {
        return horas * salon.getCostoHora();
    }
}

