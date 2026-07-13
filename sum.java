import java.util.Scanner;
public class sum {

    public static int sum_of_no(int n,int m){
        return n+m;
    }


    public static void main(String[] args) {


    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();

    int ans = sum_of_no(n,m);
    System.out.print("sum = "+ans);
    }
}
