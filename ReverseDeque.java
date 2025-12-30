import java.util.ArrayDeque;
import java.util.List;

public class ReverseDeque {
    public static void main(String[] args) {

        ArrayDeque<Integer> dq = new ArrayDeque<>(List.of(1, 2, 3, 4));

        ArrayDeque<Integer> reversed = new ArrayDeque<>();

        while (!dq.isEmpty()) {
            reversed.addFirst(dq.removeFirst());
        }

        System.out.println(reversed); 
    }
}

