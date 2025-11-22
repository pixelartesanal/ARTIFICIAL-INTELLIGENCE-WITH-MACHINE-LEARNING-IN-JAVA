package recommender;

import java.util.List;

public class RecursiveNavigator {

    public static void printListRecursive(List<?> list, int index) {
        if (index >= list.size()) return;

        System.out.println(list.get(index));
        printListRecursive(list, index + 1);
    }
}
