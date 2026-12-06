import java.util.HashMap;
import java.util.Map;

public class PairSum {

    public static boolean hasPairWithSum(int[] arr, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int num : arr) {
            int complement = target - num;
            if (seen.containsKey(complement)) {
                return true;
            }
            seen.put(num, 1);
        }
        return false;
    }

    public static int countPairsWithSum(int[] arr, int target) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        int pairCount = 0;

        for (int num : arr) {
            int complement = target - num;

            if (frequencyMap.containsKey(complement)) {
                pairCount += frequencyMap.get(complement);
            }

            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        return pairCount;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 5, 7, -1, 5};
        int targetSum = 6;

        boolean exists = hasPairWithSum(numbers, targetSum);
        int count = countPairsWithSum(numbers, targetSum);

        System.out.println("Pair exists: " + exists);
        System.out.println("Total pairs: " + count);
    }
}
