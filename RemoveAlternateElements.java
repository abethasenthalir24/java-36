import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;

public class RemoveAlternateElements {

    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>(List.of(10, 20, 30, 40, 50, 60));

        Iterator<Integer> iterator = deque.iterator();
        int index = 0;

        while (iterator.hasNext()) {
            iterator.next();

            if (index % 2 == 0) {
                iterator.remove();
            }
            index++;
        }

 
        System.out.println("Elements at odd index:");
        for (Integer num : deque) {
            System.out.print(num + " ");
        }
    }
}
