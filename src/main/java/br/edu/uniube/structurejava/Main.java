package br.edu.uniube.structurejava;

import java.util.Comparator;

/**
 * Classe principal para demonstração e validação das estruturas de dados da biblioteca StructureJava.
 * Desenvolvida para atender aos critérios da Entrega Final da disciplina de Estruturas de Dados.
 * * @author Pedro Abilio Nascimento Monteiro
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("      STRUCTUREJAVA - DEMONSTRAÇÃO COMPLETA        ");
        System.out.println("====================================================\n");

        demoSinglyLinkedList();
        demoDoublyLinkedList();
        demoStack();
        demoQueue();
        demoDeque();

        System.out.println("====================================================");
        System.out.println("   VALIDAÇÃO DE RIGOR TÉCNICO E EXCEÇÕES (IMUNIDADE)  ");
        System.out.println("====================================================");
        demoExceptionImmunity();
    }

    private static void demoSinglyLinkedList() {
        System.out.println("--- 1. LISTA SIMPLESMENTE ENCADEADA ---");
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        
        // Inserção Ordenada (addSorted)
        list.addSorted(30);
        list.addSorted(10);
        list.addSorted(20);
        System.out.println("Após inserções ordenadas (esperado [10, 20, 30]): " + list);
        
        // Inversão (reverse)
        list.reverse();
        System.out.println("Após inversão (esperado [30, 20, 10]): " + list);
        
        // Concatenação (concat)
        SinglyLinkedList<Integer> other = new SinglyLinkedList<>();
        other.addSorted(50);
        other.addSorted(40);
        list.concat(other);
        System.out.println("Após concatenação com outro grupo (esperado [30, 20, 10, 40, 50]): " + list);
        System.out.println();
    }

    private static void demoDoublyLinkedList() {
        System.out.println("--- 2. LISTA DUPLAMENTE ENCADEADA ---");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        System.out.println("Lista Dupla original: " + list);
        
        list.reverse();
        System.out.println("Lista Dupla invertida (esperado [C, B, A]): " + list);
        System.out.println();
    }

    private static void demoStack() {
        System.out.println("--- 3. PILHA (LIFO) via Composição ---");
        Stack<String> stack = new Stack<>();
        stack.push("Primeiro");
        stack.push("Segundo");
        stack.push("Terceiro");
        
        System.out.println("Elemento no topo (peek): " + stack.peek());
        System.out.println("Removendo do topo (pop): " + stack.pop());
        System.out.println("Novo topo após pop: " + stack.peek());
        System.out.println();
    }

    private static void demoQueue() {
        System.out.println("--- 4. FILA (FIFO) via Composição ---");
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);
        
        System.out.println("Desenfileirando (dequeue - esperado 100): " + queue.dequeue());
        System.out.println("Próximo da fila (peek - esperado 200): " + queue.peek());
        System.out.println();
    }

    private static void demoDeque() {
        System.out.println("--- 5. DEQUE (Estrutura Adicional Escolhida) ---");
        Deque<Double> deque = new Deque<>();
        deque.addFirst(1.5);
        deque.addLast(2.5);
        deque.addFirst(0.5);
        
        System.out.println("Remove First (esperado 0.5): " + deque.removeFirst());
        System.out.println("Remove Last (esperado 2.5): " + deque.removeLast());
        System.out.println();
    }

    private static void demoExceptionImmunity() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        System.out.println("Tentando buscar índice inválido (99) em lista vazia:");
        Integer item = list.get(99);
        
        if (item == null && list.getLastError() != null) {
            System.out.println("-> SUCESSO: O sistema não quebrou com NullPointerException!");
            System.out.println("   Mensagem interna registrada: " + list.getLastError());
        } else {
            System.out.println("-> FALHA: Comportamento inesperado.");
        }
        System.out.println();
    }
}
