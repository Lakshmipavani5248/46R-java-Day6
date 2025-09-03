public class TwinPrimesInRange
 {
    public static void main(String[] args) 
{
        int start = 1, end = 100;  
        String result = "";

        for (int i = start; i <= end - 2; i++) 
{
            if (isPrime(i) && isPrime(i + 2))
 {
                result = result + "(" + i + ", " + (i + 2) + ") ";
            }
        }

        System.out.println("Twin Primes between " + start + " and " + end + " are:");
        System.out.println(result);
    }

    public static boolean isPrime(int n)
 {
        if (n < 2) return false;
        for (int i = 2; i <= n / 2; i++) 
{
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
