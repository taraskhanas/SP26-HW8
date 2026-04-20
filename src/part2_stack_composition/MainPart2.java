package part2_stack_composition;

public class MainPart2 {
    public static void main(String[] args) {
        StackComposition<String> stack = new StackComposition<>();

        System.out.println("Part 2. Stack using composition");
        System.out.println("Is empty: " + stack.isEmpty());

        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println("Stack after pushes: " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println("Is empty: " + stack.isEmpty());
    }
}