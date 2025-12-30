class Main {
    public static void main(String[] args) {
        int[] arr = {5, 3, 9, 1, 7};
        int target = 1;

        int result = linearSearch(arr, 0, target);

        if (result == -1)
            System.out.println("Element not found");
        else
            System.out.println("Element found at index: " + result);
    }

    static int linearSearch(int[] arr, int index, int target) {
        if (index == arr.length)
            return -1;

        if (arr[index] == target)
            return index;

        return linearSearch(arr, index + 1, target);
    }
}
