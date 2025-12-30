class Main {
    public static void main(String[] args) {
        int[] set = {1, 2, 3};
        int target = 3;
        System.out.println("Subsets with sum " + target + " are:");
        sumOfSubsets(set, target, 0, new int[set.length], 0, 0);
    }

    static void sumOfSubsets(int[] set, int target, int index, int[] subset, int subsetSize, int currentSum) {
        if (currentSum == target) {
            System.out.print("{ ");
            for (int i = 0; i < subsetSize; i++) {
                System.out.print(subset[i] + " ");
            }
            System.out.println("}");
            return;
        }

        if (index == set.length || currentSum > target) {
            return;
        }

        subset[subsetSize] = set[index];
        sumOfSubsets(set, target, index + 1, subset, subsetSize + 1, currentSum + set[index]);
        sumOfSubsets(set, target, index + 1, subset, subsetSize, currentSum);
    }
}
