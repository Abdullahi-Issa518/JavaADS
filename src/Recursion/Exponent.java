package Recursion;
import java.util.Scanner;
public class Exponent {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an exponent: ");
        int n = scanner.nextInt();
        System.out.println("Enter a base: ");
        int exponent = scanner.nextInt();
        System.out.println(exponent(n, exponent));
    }
    public static long exponent(int n, int exponent){
        return xExponent(1, n, exponent);
    }
    public static long xExponent(int total, int counter, int exponent){
        if (counter < 1){
            return total;
        }
        total*= exponent;
        return xExponent(total, counter -  1, exponent);
    }
}
