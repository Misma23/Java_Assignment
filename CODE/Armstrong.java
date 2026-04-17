public class Armstrong {
    public static void main(String[] args) {
        int n = 153;
        int temp = n, digits = 0;

        // Count digits
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        temp = n;
        int sum = 0;

        // Calculate sum of powers
        while (temp > 0) {
            int d = temp % 10;
            int pow = 1;

            for (int i = 0; i < digits; i++) {
                pow *= d;
            }

            sum += pow;
            temp /= 10;
        }

        // Check Armstrong
        if (sum == n)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}