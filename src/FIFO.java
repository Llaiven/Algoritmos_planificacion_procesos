import java.util.*;

public class FIFO {
    public static void main(String[] args) {
        List<Proceso> procesos = Arrays.asList(
                new Proceso("P1", 0, 4, 2),
                new Proceso("P2", 1, 3, 1),
                new Proceso("P3", 2, 1, 3)
        );

        int tiempoActual = 0;
        for (Proceso p : procesos) {
            if (tiempoActual < p.tiempoLlegada)
                tiempoActual = p.tiempoLlegada;

            System.out.println("Ejecutando " + p.nombre + " desde " + tiempoActual + " hasta " + (tiempoActual + p.duracion));
            tiempoActual += p.duracion;
        }
    }
}
