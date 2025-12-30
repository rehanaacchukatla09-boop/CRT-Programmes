class Main {
    public static void main(String[] args) {
        int n = 3; // number of disks
        solveHanoi(n, 'A', 'C', 'B');
    }

    static void solveHanoi(int n, char source, char target, char auxiliary) {
        if (n == 0)
            return;

        solveHanoi(n - 1, source, auxiliary, target);
        System.out.println("Move disk " + n + " from " + source + " to " + target);
        solveHanoi(n - 1, auxiliary, target, source);
    }
}
