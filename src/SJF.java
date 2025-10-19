import java.util.*;

public class SJF {
    public static void main(String[] args) {
        List<Proceso> procesos = new ArrayList<>(Arrays.asList(
                new Proceso("P1", 0, 4, 2),
                new Proceso("P2", 1, 3, 1),
                new Proceso("P3", 2, 1, 3)
        ));

        procesos.sort(Comparator.comparingInt(p -> p.duracion));

        int tiempo = 0;
        for (Proceso p : procesos) {
            if (tiempo < p.tiempoLlegada)
                tiempo = p.tiempoLlegada;
            System.out.println("Ejecutando " + p.nombre + " desde " + tiempo + " hasta " + (tiempo + p.duracion));
            tiempo += p.duracion;
        }
    }
}
