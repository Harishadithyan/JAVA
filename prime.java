public class Main {
    public static void main(String[] args) {
        int n = 5;
        int sum = 0;

        for(int i = 2; i <= n; i++) {
            int count = 0;
            for(int j = 1; j <= i; j++) {
                if(i % j == 0) {
                    count++;
                }
            }
            if(count == 2) {
                sum += i;
            }
        }

        System.out.println("Sum of prime numbers from 1 to " + n + " is: " + sum);
    }
}
