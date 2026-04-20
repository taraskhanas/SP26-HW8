package part4_queue_composition;

public class MainPart4 {
    public static void main(String[] args) {
        QueueComposition<String> queue = new QueueComposition<>();

        System.out.println("Part 4. Queue using composition");
        System.out.println("Is empty: " + queue.isEmpty());

        queue.enqueue("First");
        queue.enqueue("Second");
        queue.enqueue("Third");

        System.out.println("Queue after enqueues: " + queue);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Queue after dequeue: " + queue);
        System.out.println("Size: " + queue.size());
        System.out.println("Is empty: " + queue.isEmpty());
    }
}