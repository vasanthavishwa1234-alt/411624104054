import java.util.Scanner;
public class Day11 {
     public static boolean isPrime(int n){
        if (n<=1){
            return false;
        }
        for (int i=2;i*i<=n;i++){
            if (n%i== 0){
                return false;
            }
        }
        return true;
    }
    public static void factors(int n){
        System.out.print("Factors of "+n+": ");
        for(int i=1;i<=n;i++){
            if(n%i==0){
                System.out.print(i+" ");
                
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int primeCount = 0;
        int fact_count = 0;
        System.out.println("Enter N Value: ");
        int n = sc.nextInt();
        for(int i=1;i<=num;i++){
            if(isPrime(i)){
                primeCount++;
            }
        }
        for(int i=1;i<=num;i++){
            if(num%i==0){
                fact_count++;
            }
        }
        int count=0;
        for(int i=1;i<Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println("The facter of n  is: "+i);
                count+=2;
            }
        }
        System.out.println("The a value to find gcd is: ");
            int a = sc.nextInt();
            int gcd=1;
            for(int i=1;i<=Math.min(n,a);i++){
                if(n%i==0 && a%i==0){
                    gcd=i;
                }
            }
        System.out.println("using euclidean algorithm");
        int x=n;
        int y=a;
        while(y!=0){
            int temp=y;
            y=x%y;
            x=temp;
        }
        System.out.println("Enter the value for lcm: ");
        int m = sc.nextInt();
        int lcm=(n*m)/gcd;
        System.out.println("The LCM of "+n+" and "+m+" is: "+lcm);
        System.out.println("The GCD of "+n+" and "+a+" is: "+x);
        System.out.println("The GCD of "+n+" and "+a+" is: "+gcd);
        System.out.println("The number of facters of n is:"+count);
        System.out.println("Number of primes: " + primeCount);
        System.out.println("Number of factors: " + fact_count);
        factors(n);
        sc.close();
    }
}