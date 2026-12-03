public class Queue<E> {
    /// Imported from the lecture 15 slides
    /// Creates linked list for storingf queue elements
    private final MyLinkedList<E> myQueue = new MyLinkedList<>();

    /// adds an element to the end of the queue
    public void enqueue(E item) {
        myQueue.addLast(item);
    }

    /// removes and returns the element at the front of the queue
    public E dequeue() {
        return myQueue.removeFirst();
    }

    /// returns the element at the front of the queue without removing it
    public E peek() {
        return myQueue.peek();
    }

    /// returns the number of elements in the queue
    public int size() {
        return myQueue.size();
    }

    /// returns true if the queue is empty, false otherwise
    public boolean isEmpty() {
        return myQueue.size() == 0;
    }

    /// returns a string representation of the queue
    public String toString() {
        return myQueue.toString();
    }
}