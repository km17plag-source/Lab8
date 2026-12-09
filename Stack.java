/**
 * Implements a generic stack.  
 * 
 * @author Kyra Plagainos
 * @version 12/9/2026
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    
    public void push(E element)
    {
        head = new Node<E>(element, head);
    }

    public E pop()
    {
        if (isEmpty()) return null;
        E result = head.value;
        head = head.next;
        return result;
    }
    
    public E peek()
    {
        if (isEmpty()) return null;
        return head.value;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public void clear()
    {
        head = null;
    }
    
    public int search(Object obj){
        int pos = 1;
        Node<E> current = head;
        while (current != null){
            if (obj == null ? current.value == null : obj.equals(current.value)){
                return pos;
            }
            current = current.next;
            pos++;
        }
        return -1;
    }
    
    public String toString()
    {
        String result = "";
        Node<E> current = head;
        while (current != null)
        {
            result = result + current.value;
            if (current.next != null) result = result + " ";
            current = current.next;
        }
        return result;
    }
}

