class Main {
    public static void main(String[] args) {
        int n = 50; 
        printLexicographical(1, n);
    }

    static void printLexicographical(int current, int n) {
        if (current > n)
            return;

        System.out.print(current + " ");

        for (int i = 0; i <= 9; i++) {
            int next = current * 10 + i;
            if (next > n) 
                return;
            printLexicographical(next, n);
        }
    }
}
