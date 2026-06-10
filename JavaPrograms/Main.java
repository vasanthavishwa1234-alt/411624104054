import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int vowel_count=0;
        int digit_count=0;
        int letter_count=0;
        int uppercase_count=0;
        int lowercase_count=0;
        int frequency =0;

        System.out.println("Enter a string:");
        char[] str = sc.nextLine().toCharArray();

        for (int i = 0; i < str.length; i++) {
            System.out.print(str[i] + " ");
            count++;
        
        }
   

        System.out.println();
        System.out.println("Total characters: " + count);
        System.out.println("Rerverse String: ");
         for(int i=str.length-1;i>=0;i--){
            System.out.print(str[i] + " ");
            char tempy = str[i];
        }
       
        System.out.println();
        for(int i=0;i<str.length;i++){
            frequency=0;
            for(int j=0;j<str.length;j++){
                if(str[i]==str[j])
                frequency++;
            }
        System.out.println("Frequency of " + str[i] + ": " + frequency);
        }
        for (int i = 0; i < str.length; i++) {

            if(str[i]=='a' || str[i]=='e' || str[i]=='i' || str[i]=='o' || str[i]=='u')
            vowel_count++;
            if(str[i]>='0' && str[i]<='9')
            digit_count++;
            if((str[i]>='a' && str[i]<='z') || (str[i]>='A' && str[i]<='Z'))
            letter_count++;
            if(str[i]>='A' && str[i]<='Z')
            uppercase_count++;
            if(str[i]>='a' && str[i]<='z')
            lowercase_count++;
        }
        
        System.out.println("Total vowels: " + vowel_count);
        System.out.println("Total digits: " + digit_count);
        System.out.println("Total letters: " + letter_count);
        System.out.println("Total uppercase letters: " + uppercase_count);
        System.out.println("Total lowercase letters: " + lowercase_count);

        sc.close();
    }
}