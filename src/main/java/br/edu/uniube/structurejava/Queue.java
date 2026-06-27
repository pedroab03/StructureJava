package br.edu.uniube.structurejava;

public class Queue<T> {
    private SinglyLinkedList<T> list = new SinglyLinkedList<>();

    public void enqueue(T data) {
        list.addLast(data);
    }

    public T dequeue() {
        if (list.size() == 0) return null;
        T data = list.get(0);
        
        SinglyLinkedList<T> temp = new SinglyLinkedList<>();
        for (int i = 1; i < list.size(); i++) {
            temp.addLast(list.get(i));
        }
        list = temp;
        return data;
    }

    public T peek() {
        if (list.size() == 0) return null;
        return list.get(0);
    }

    public int size() { return list.size(); }
}
