package part3_queue_inheritance;

public class MainPart3 {
    public static void main(String[] args) {
        QueueInheritance<Integer> queue = new QueueInheritance<>();

        System.out.println("Part 3. Queue using inheritance");
        System.out.println("Is empty: " + queue.isEmpty());

        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);

        System.out.println("Queue after enqueues: " + queue);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Queue after dequeue: " + queue);
        System.out.println("Size: " + queue.size());
        System.out.println("Is empty: " + queue.isEmpty());
    }
}