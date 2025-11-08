package app;

import model.Paciente;
import heap.BinaryHeap;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;

public class MainHeap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BinaryHeap heap = new BinaryHeap(100);

        PriorityQueue<Paciente> colaNativa = new PriorityQueue<>(
            Comparator.<Paciente>comparingInt(Paciente::getPrioridad).reversed()
            .thenComparingLong(Paciente::getLlegada)
        );

        while (true) {
            System.out.println("\n=== SISTEMA DE ATENCION ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Atender siguiente (Heap manual)");
            System.out.println("3. Atender siguiente (Cola nativa)");
            System.out.println("4. Mostrar cola (Heap manual)");
            System.out.println("5. Mostrar cola (Cola nativa)");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine();

            if (op.equals("1")) {
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Prioridad (1-10): ");
                int pr = Integer.parseInt(sc.nextLine());
                long tiempo = System.currentTimeMillis();
                Paciente p = new Paciente(nombre, pr, tiempo);
                heap.insertar(p);
                colaNativa.add(p);
                System.out.println("Paciente registrado.");
            } else if (op.equals("2")) {
                Paciente p = heap.extraer();
                System.out.println(p == null ? "No hay pacientes." : "Atendido (manual): " + p);
            } else if (op.equals("3")) {
                Paciente p = colaNativa.poll();
                System.out.println(p == null ? "No hay pacientes." : "Atendido (nativa): " + p);
            } else if (op.equals("4")) {
                heap.mostrar();
            } else if (op.equals("5")) {
                colaNativa.forEach(System.out::println);
            } else if (op.equals("6")) {
                break;
            }
        }
    }
}
