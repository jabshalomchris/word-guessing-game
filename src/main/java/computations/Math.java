package computations;

public class Math {

    public static int countDivisors(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        
        return count;
    }

    public static int gcd(int n1, int n2) {
        if (n2 == 0) {
            return n1;
        }
        return gcd(n2, n1 % n2);
    }

     public static boolean isPowerOfTwo(int n){
       if ( n < 1) return false;
       else if (n == 1) return true;
       else if (n % 2 != 0) return false;
       return isPowerOfTwo((n/2));
    }

    public static void main(String[] args){
        int n = 1;
        while (isPowerOfTwo(gcd(countDivisors(n), countDivisors(n * n * n)))){
            n++;
        }
        System.out.println(n);
    }
}
