class Main {
    public static void main(String[] args) {
        int n = 5;
        methodA(n);
    }

    static void methodA(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            methodB(n - 1); // Calls methodB
        }
    }

    static void methodB(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            methodA(n / 2); // Calls methodA
        }
    }
}
