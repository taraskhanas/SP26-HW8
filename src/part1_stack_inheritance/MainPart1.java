package part1_stack_inheritance;

public class MainPart1 {
    public static void main(String[] args) {
        StackInheritance<Integer> stack = new StackInheritance<>();

        System.out.println("Part 1. Stack using inheritance");
        System.out.println("Is empty: " + stack.isEmpty());

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack after pushes: " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println("Is empty: " + stack.isEmpty());
    }
}