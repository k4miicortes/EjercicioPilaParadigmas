package autonoma.pila.models;

import java.util.EmptyStackException;

/**
 *
 * @author kamii
 */
public class PilaGenerica<T> {

    private NodeGenerico<T> head;
    private int size;

    public PilaGenerica() {
        this.head = null;
        this.size = 0;

    }

    public void push(T value) {
        NodeGenerico<T> nuevoNodo = new NodeGenerico(value);
        nuevoNodo.setBelow(head);
        head = nuevoNodo;
        size += 1;
    }

    public T pop() {
        
        if(isEmpty()){
            throw new EmptyStackException();
        }
        
        T removedValue;
        removedValue = head.getValue();
        head = head.getBelow();
        size -=1;
        return removedValue;

    }

    public  T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return head.getValue();
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }
}
