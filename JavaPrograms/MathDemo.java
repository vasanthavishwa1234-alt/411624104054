import java.util.Scanner;
public class MathDemo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum=0;
       int count=0;

        System.out.println("Enter a value");
        int a = sc.nextInt();

        System.out.println("Enter b value");
        int b = sc.nextInt();

        System.out.println("Max value "+ Math.max(a,b));
        System.out.println("Min value "+ Math.min(a,b));
        System.out.println("Absolute value "+ Math.abs(a));
        System.out.println("Absolute value " +Math.abs(b));
        System.out.println("Power " +Math.pow(a,b));
        System.out.println("Floor Value "+Math.floor(a));

        System.out.println("Enter n value");
        int n = sc.nextInt();

        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }     
           }
           if(n==sum)
            System.out.println("Perfect Number");
           
           else
            System.out.println("Not a Perfect Number");

           /*System.out.println("Enter Num value");
              int num = sc.nextInt();

              int temp=num;
              int var=num;

              while(num>0){
                 num =num/10;
                count++;
              }   
              while(temp !=0){
                int digits= temp%10;
             sum=sum+(int)Math.pow(num,temp);
             var=var/10;
              }
              if(var==num){
                System.out.println("Amstrong number");
              }
              else{
                System.out.println("Not Amstrong Number");
              }*/
             boolean Check = false;
             System.err.println("Enter num value");
             int num = sc.nextInt();
             for(int i=1;i<=num;i++){
                if(num%i==0){
                  Check=false;
                  break;
                }
              }
              if(Check==false){
                  System.out.println("Prime Number");
              }
              else{
                  System.out.println("Not a Prime Number");
              }
            
            
            }
}