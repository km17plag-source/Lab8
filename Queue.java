/**
 * Implements a generic queue.
 * 
 * @author Kyra Plagainos
 * @version 12/9/2026
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    // my code below
    
    public void enqueue(E element)
    {
        Node<E> newNode = new Node<E>(element, null);
        if (isEmpty())
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
    }

    public E getFront()
    {
        if (isEmpty())
        {
            return null;
        }
        return head.value;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public void clear()
    {
        head = null;
        tail = null;
    }

    public E dequeue()
    {
        if (isEmpty())
        {
            return null;
        }
        E result = head.value;
        head = head.next;
        if (head == null)
        {
            tail = null;
        }
        else
        {
            head.previous = null;
        }
        return result;
    }
    
    public String toString()
    {
        String result = "";
        Node<E> current = head;
        while (current != null)
        {
            result = result + current.value;
            if (current.next != null)
            {
                result = result + " ";
            }
            current = current.next;
        }
        return result;
    }
}
