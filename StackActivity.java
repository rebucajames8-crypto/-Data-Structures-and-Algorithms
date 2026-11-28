
import java.util.Stack;

public class StackActivity {
    public static void main(String[] args) {

        Stack<String> books = new Stack<>();

        // Push elements
        books.push("Book 1");
        books.push("Book 2");
        books.push("Book 3");

        System.out.println("Stack: " + books);

        // Peek the top element
        System.out.println("Top Element: " + books.peek());

        // Pop an element
        System.out.println("Removed: " + books.pop());

        // Display remaining elements
        System.out.println("Updated Stack: " + books);
    }
}
