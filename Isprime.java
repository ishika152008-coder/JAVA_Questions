import java.util.Scanner;

public class Isprime {

    public static boolean  prime(int n){
        boolean Isprime = true;
        for(int i=1;i<=n;i++){
            for(int j=2;j*j<=n;j++){
                if(n%j==0){
                    Isprime = false;
                    break;
                }
            }
        }return Isprime;
    }
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    
    boolean ans = prime(n);

    if(ans){
        System.out.print("prime");
    }else{
        System.out.print("not prime");
    }

    }
}
