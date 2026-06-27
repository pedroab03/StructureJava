package br.edu.uniube.structurejava;

public class SinglyLinkedList<T> {
    private Node<T> head;
    private int size;
    private String lastError;

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    @SuppressWarnings("unchecked")
    public void addSorted(T data) {
        lastError = null;
        Node<T> newNode = new Node<>(data);
        if (head == null || ((Comparable<T>) data).compareTo(head.data) <= 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && ((Comparable<T>) current.next.data).compareTo(data) < 0) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    public void reverse() {
        lastError = null;
        Node<T> prev = null;
        Node<T> current = head;
        Node<T> next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    public void concat(SinglyLinkedList<T> other) {
        lastError = null;
        if (other == null || other.head == null) return;
        
        Node<T> otherCurrent = other.head;
        while (otherCurrent != null) {
            this.addLast(otherCurrent.data);
            otherCurrent = otherCurrent.next;
        }
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            lastError = "Índice fora dos limites: " + index;
            return null;
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int size() { return size; }
    public String getLastError() { return lastError; }

    @Override
    public String toString() {
        if (head == null) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        return sb.append("]").toString();
    }
}
