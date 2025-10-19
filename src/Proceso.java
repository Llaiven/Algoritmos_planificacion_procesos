public class Proceso {
    String nombre;
    int tiempoLlegada;
    int duracion;
    int prioridad;

    public Proceso(String nombre, int tiempoLlegada, int duracion, int prioridad) {
        this.nombre = nombre;
        this.tiempoLlegada = tiempoLlegada;
        this.duracion = duracion;
        this.prioridad = prioridad;
    }
}
