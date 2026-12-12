import java.util.*;

public class Main {
    public static List<Integer> topKPotions(int[] potencies, int k) {
        List<Integer> result = new ArrayList<>();
        if (potencies == null || k <= 0) return result;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int p : potencies) {
            minHeap.offer(p);
            if (minHeap.size() > k) minHeap.poll();
        }
        result.addAll(minHeap);
        result.sort(Collections.reverseOrder());
        return result;
    }

    // test cases
    static int passed = 0, failed = 0;

    static void check(String name, int[] input, int k, List<Integer> expected) {
        List<Integer> actual = topKPotions(input, k);
        if (actual.equals(expected)) {
            passed++;
            System.out.println("PASS " + name + ": " + actual);
        } else {
            failed++;
            System.out.println("FAIL " + name + ": got " + actual + ", expected " + expected);
        }
    }

    public static void main(String[] args) {
        check("sample 1", new int[]{20, 10, 30, 50, 40}, 3, Arrays.asList(50, 40, 30));
        check("sample 2", new int[]{5, 8, 12, 3}, 2, Arrays.asList(12, 8));
        check("k equals length", new int[]{3, 1, 2}, 3, Arrays.asList(3, 2, 1));
        check("k larger than length", new int[]{4, 9}, 5, Arrays.asList(9, 4));
        check("k is zero", new int[]{1, 2, 3}, 0, Collections.<Integer>emptyList());
        check("empty array", new int[]{}, 2, Collections.<Integer>emptyList());
        check("duplicates", new int[]{7, 7, 3, 7, 1}, 2, Arrays.asList(7, 7));
        check("negative numbers", new int[]{-5, -1, -9, -3}, 2, Arrays.asList(-1, -3));
        check("k is one", new int[]{6, 2, 11, 4}, 1, Arrays.asList(11));

        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
