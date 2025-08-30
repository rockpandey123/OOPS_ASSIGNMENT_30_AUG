import java.util.Scanner;
public class ass{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        1. Sum of Natural Numbers

        int num = 5;
        int sum = 0;
        for(int i = 1; i<=num; i++){
            sum = sum + i;
        }
        System.out.println(sum);

        2. Multiplication Table

        int num = sc.nextInt();
        for(int i = 1; i<=10; i++){
            System.out.println(num + " x "+ i + " = "+ num * i);

        }

        3. Factorial of a Number

        int num = 5;
        int fact = 1;
        for(int i = 1; i<=num; i++){
            fact = fact * i;
        }
        System.out.println(fact);
        

        5. Sum of Digits

        int num = 123456789;
        int count = 0;
        while(num > 0){
            int rem = num % 10;
            count += 1;
            num /= 10;

        }
        System.out.println(count);


     6. Palindrome Number
        int num = 121;
        int org = num;
        int rev = 0;
        while(num > 0){
            int rem = num % 10;
            rev = rev * 10 + rem;
            num /= 10;

        }
        if(rev == org){
            System.out.println("Palindrome.");
        }else{
            System.out.println("Not Palindrome.");
        }


    7. Fibonacci Series
        int n = sc.nextInt();
        int a=0;
        int b=1;
        int c;
        for(int i=0;i<n;i++){
            c=a+b;
            a=b;
            b=c;
        }
        System.out.println(a);




    8. Prime Number Check
        int n = sc.nextInt();
        int c=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                c++;
            }
        }
        if(c==2){
            System.out.println(" prime");
        }
        else{
            System.out.println("not prime");
        }



        9. Armstrong Number
        int n = sc.nextInt();
        int sum=0;
        int temp=n;
        while(temp>0){
            int digit = temp%10;
            sum+=digit*digit*digit;
            temp/=10;
        }
        if(sum==n){
            System.out.println("Armstrong");
        }
        else{
            System.out.println("Not Armstrong");
        }


        10 strong number

        int n = sc.nextInt();
        int sum=0;
        int temp=n;
        while(n>0){
            int digit = n%10;
            int fact=1;

                for(int j=1;j<=digit;j++){
                fact=fact*j;
            }
            sum=sum+fact;
            n/=10;

        }
        if(sum==temp){
            System.out.println("strong");
        }
        else{
            System.out.println("not strong");
        }

       
    }
}