public class Pila<T> {
    private static class Nodo<T> {
        T val;
        Nodo<T> next;
        Nodo(T v, Nodo<T> n) { val = v; next = n; }
    }

    private Nodo<T> top;
    private int size;

    public void push(T v) {
        top = new Nodo<>(v, top);
        size++;
    }

    public T pop() {
        if (top == null) return null;
        T v = top.val;
        top = top.next;
        size--;
        return v;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
