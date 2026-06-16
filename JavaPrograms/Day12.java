import java.util.Scanner;
public class Day12{

    public static void sum(int a, int b, int c){
        int sum= a+b+c;
        System.out.println("sum of "+a+", "+b+" and "+c+" is "+sum);
    }
    public static void product(int a, int b , int c){
        int product= a*b*c;
        System.out.println("product of "+a+", "+b+" and "+c+" is "+product);
    }

    public static int sumofn(int i, int n){
        if(i>n){
            return 0;
        }
        return i+sumofn(i+1,n);
    }
    public static int printn(int n){
        if(n==0){
            return 0;
        }
        System.out.println(n);
        return printn(n-1);
    }
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        return n*factorial(n-1);
    }
    public static int sumofdigits(int r){
        if(r==0){
            return 0;
        }
        return r%10+sumofdigits(r/10);
    }
    public static int fibonacci_series(int f){
        if(f==0){
            return 0;
        }
        if(f==1){
            return 1;
        }
        return fibonacci_series(f-1)+fibonacci_series(f-2);
    }
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("sum of three numbers using method");
            System.out.println("enter first number");
            int a= sc.nextInt();
            System.out.println("enter second number");
            int b= sc.nextInt();
            System.out.println("enter third number");
            int c= sc.nextInt();
            sum(a,b,c);
            product(a,b,c);
            System.out.println("Recursion");
            System.out.println("enter first number");
            int n= sc.nextInt();
            System.out.println("sum of numbers from 1 to "+n+" is "+sumofn(1,n));
            System.out.println("Numbers from "+n+" to 1 are:");
            printn(n);
            System.out.println("Factorial of "+n+" is "+factorial(n));
            System.out.println("enter a number to find sum of digits");
            int r= sc.nextInt();
            System.out.println("sum of digits of "+r+" is "+sumofdigits(r));
            System.out.println("enter a number to find fibonacci");
            int f= sc.nextInt();

            System.out.println("Fibonacci of "+f+" is "+fibonacci_series(f));
        }
    }
}