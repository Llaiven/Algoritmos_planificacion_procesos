import java.util.*;

public class RoundRobin {
    public static void main(String[] args) {
        int quantum = 2;
        Queue<Proceso> cola = new LinkedList<>();
        cola.add(new Proceso("P1", 0, 5, 1));
        cola.add(new Proceso("P2", 1, 3, 2));
        cola.add(new Proceso("P3", 2, 4, 1));

        int tiempo = 0;
        while (!cola.isEmpty()) {
            Proceso p = cola.poll();
            int ejecutar = Math.min(quantum, p.duracion);
            System.out.println("Ejecutando " + p.nombre + " desde " + tiempo + " hasta " + (tiempo + ejecutar));
            tiempo += ejecutar;
            p.duracion -= ejecutar;
            if (p.duracion > 0)
                cola.add(p);
        }
    }
}