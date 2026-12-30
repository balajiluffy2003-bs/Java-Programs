class DecimalToBinary {
    public static void main(String[] args) {
        int n = 10;
        int r;
        String res = "";

        while (n > 0) {
            r = n % 2;
            res = r + res;
            n = n / 2;
        }

        System.out.println("Binary = " + res);
    }
}
