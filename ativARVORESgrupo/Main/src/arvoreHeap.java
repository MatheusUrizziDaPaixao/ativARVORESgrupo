import java.util.*;

class Main {
    public static void main(String[] args) {
        arvoreHeap maxHeap = new arvoreHeap();

        // Insert
        maxHeap.insert(40);
        maxHeap.insert(50);
        maxHeap.insert(30);
        maxHeap.insert(100);
        maxHeap.insert(60);

        System.out.print("Heap após inserções: ");
        maxHeap.printHeap();

        // Remove no maior
        System.out.println("Elemento removido (Maior): " + maxHeap.extractMax());

        System.out.print("Heap após a remoção: ");
        maxHeap.printHeap();
    }
}

public class arvoreHeap {
    private ArrayList<Integer> heap;

    public arvoreHeap() {
        this.heap = new ArrayList<>();
    }

    // Retorna o tamanho atual da heap
    public int size() {
        return heap.size();
    }

    // inserção
    public void insert(int value) {
        heap.add(value); // Adiciona no final da árvore
        heapifyUp(heap.size() - 1); // Ajusta recursivamente para cima
    }

    // Método recursivo para subir o elemento até a posição correta
    private void heapifyUp(int index) {
        if (index == 0) return; // Chegou na raiz

        int parentIndex = (index - 1) / 2;

        // Se o elemento atual for maior que o pai, viola Max-Heap
        if (heap.get(index) > heap.get(parentIndex)) {
            swap(index, parentIndex);
            heapifyUp(parentIndex); // Chamada recursiva para continuar subindo
        }
    }

    // remoção
    public int extractMax() {
        if (heap.isEmpty()) {
            throw new RuntimeException("A Heap está vazia!");
        }

        int max = heap.get(0); // Guarda o maior valor/a raíz
        int lastElement = heap.remove(heap.size() - 1); // Remove o último elemento

        if (!heap.isEmpty()) {
            heap.set(0, lastElement); // Coloca o último elemento na raíz
            heapifyDown(0); // Ajusta recursivamente para baixo
        }

        return max;
    }

    // Método recursivo para descer o elemento até a posição correta
    private void heapifyDown(int index) {
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;
        int largest = index; // Assume inicialmente que o atual é o maior

        // Verifica se o filho da esquerda existe e é maior que o atual
        if (leftChild < heap.size() && heap.get(leftChild) > heap.get(largest)) {
            largest = leftChild;
        }

        // Verifica se o filho da direita existe e é maior que o maior encontrado até agora
        if (rightChild < heap.size() && heap.get(rightChild) > heap.get(largest)) {
            largest = rightChild;
        }

        // Se o maior não for o próprio nó atual, troca e continua descendo
        if (largest != index) {
            swap(index, largest);
            heapifyDown(largest); // Chamada recursiva para continuar descendo
        }
    }

    // métodos auxiliares
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void printHeap() {
        System.out.println(heap);
    }
}