package br.edu.uniube.structurejava;

public class Stack<T> {
    private SinglyLinkedList<T> list = new SinglyLinkedList<>();

    public void push(T data) {
        list.addLast(data);
    }

    public T pop() {
        if (list.size() == 0) return null;
        T data = list.get(list.size() - 1);
        
        // Remove logic re-implemented via composition tracking
        SinglyLinkedList<T> temp = new SinglyLinkedList<>();
        for (int i = 0; i < list.size() - 1; i++) {
            temp.addLast(list.get(i));
        }
        list = temp;
        return data;
    }

    public T peek() {
        if (list.size() == 0) return null;
        return list.get(list.size() - 1);
    }

    public int size() { return list.size(); }
}
