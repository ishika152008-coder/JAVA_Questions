import java.util.Scanner;
public class factorial {

    public static int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        int factorial = 1;
        for(int i=n;i>=1;i--){
            factorial *= i;
        }
        return factorial;
    }

    
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    int ans = fact(n);
    System.out.print("factorial of number is = "+ans);
    }
}
