class Main {
    public static void main(String[] args) {
        int n = 7;

        System.out.println("Fibonacci series:");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }

    static int fibonacci(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;

        // Binary / Tree recursion
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
