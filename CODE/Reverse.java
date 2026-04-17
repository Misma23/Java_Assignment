class Reverse {
    public static void main(String[] args) {
        int n = 153;

        long rev = 0;
        int temp = n;

        while (temp != 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;

            if (rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) {
                System.out.println(0);
                return;
            }
        }

        System.out.println(rev);
    }
}