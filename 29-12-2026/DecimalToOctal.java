class DecimalToOctal {
    public static void main(String[] args) {
        int n = 10;
        int r;
        String res = "";

        while (n > 0) {
            r = n % 8;
            res = r + res;
            n = n / 8;
        }

        System.out.println("octal = " + res);
    }
}