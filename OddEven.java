import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = sc.nextInt();
        sc.close();
        System.out.println(OddEvenfunc(num));

    }

    static String OddEvenfunc(int num){
        if(num%2==0)
            return "Even";
        else
            return "Odd";
    }
    
}
