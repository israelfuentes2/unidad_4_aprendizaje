package heap;

import model.Paciente;

public class BinaryHeap {
    private Paciente[] heap;
    private int size;

    public BinaryHeap(int capacidad) {
        heap = new Paciente[capacidad];
        size = 0;
    }

    private int padre(int i) { return (i - 1) / 2; }
    private int izq(int i) { return 2 * i + 1; }
    private int der(int i) { return 2 * i + 2; }

    private boolean mayor(Paciente a, Paciente b) {
        if (a.getPrioridad() > b.getPrioridad()) return true;
        if (a.getPrioridad() == b.getPrioridad())
            return a.getLlegada() < b.getLlegada(); 
        return false;
    }

    public void insertar(Paciente p) {
        heap[size] = p;
        int i = size;
        size++;

        while (i != 0 && mayor(heap[i], heap[padre(i)])) {
            Paciente temp = heap[i];
            heap[i] = heap[padre(i)];
            heap[padre(i)] = temp;
            i = padre(i);
        }
    }

    public Paciente extraer() {
        if (size == 0) return null;
        Paciente raiz = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return raiz;
    }

    private void heapify(int i) {
        int iz = izq(i);
        int de = der(i);
        int mayor = i;

        if (iz < size && mayor(heap[iz], heap[mayor])) mayor = iz;
        if (de < size && mayor(heap[de], heap[mayor])) mayor = de;

        if (mayor != i) {
            Paciente temp = heap[i];
            heap[i] = heap[mayor];
            heap[mayor] = temp;
            heapify(mayor);
        }
    }

    public boolean vacio() { return size == 0; }

    public void mostrar() {
        for (int i = 0; i < size; i++) {
            System.out.println(heap[i]);
        }
    }
}
