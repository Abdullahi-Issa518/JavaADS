package Recursion;
import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an index to computer the fibonacci number: ");
        int n = scanner.nextInt();
        System.out.println(fibonacciNumber(n));
    }
    public static long fibonacciNumber(long n){
        if (n == 0){
            return 0;
        } else if (n == 1) {
            return 1;
        }
        return fibonacciNumber(n-1) + fibonacciNumber(n-2);
    }
}
