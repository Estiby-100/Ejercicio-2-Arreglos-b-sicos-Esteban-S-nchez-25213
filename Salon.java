/*
 * Clase: Main
 * Autor: Esteban Sánchez
 * Carné: 25213
 * Descripción:Representa un salón en el centro de eventos
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 * Fecha de creación: 23/08/2025
 * Última modificación: 23/08/2025
 */
public class Salon {

    // Atributos
    private int numero;          // Identificador único del salón
    private int capacidad;       // Capacidad máxima de personas
    private double costoHora;    // Costo de alquiler por hora
    private String tipo;         // "Pequeño", "Mediano" o "Grande"
    private boolean disponible;  // true = libre, false = ocupado

    // Constructor
    public Salon(int numero, int capacidad, double costoHora, String tipo, boolean disponible) {
        if (capacidad >= 0) {
            this.capacidad = capacidad;
        } else {
            this.capacidad = 0;
        }

        if (costoHora >= 0) { 
            this.costoHora = costoHora;
        } else {
            this.costoHora = 0.0;
        }

        if (tipo != null && !tipo.equals("")) {  //Aquí se realiza una validación simple
            this.tipo = tipo;
        } else {
            this.tipo = "Pequeño";  // Valor por defecto si no se proporciona un tipo válido    
        }

        this.numero = numero;
        this.disponible = disponible;
    }

    // Constructor (disponible = true)
    public Salon(int numero, int capacidad, double costoHora, String tipo) {
        this(numero, capacidad, costoHora, tipo, true);
    }

    //Getters y Setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad >= 0) {
            this.capacidad = capacidad;
        }
    }

    public double getCostoHora() {
        return costoHora;
    }

    public void setCostoHora(double costoHora) {
        if (costoHora >= 0.0) {
            this.costoHora = costoHora;
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo != null && !tipo.equals("")) {
            this.tipo = tipo;
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    
    public void ocupar() {
        this.disponible = false;
    }

    public void liberar() {
        this.disponible = true;
    }
}
