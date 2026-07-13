import java.util.Scanner;
public class max_of_3 {

    public static int max(int a,int b,int c){

        if(a>b && a>c){
            return a;
        }else if(b>c){
            return b;
        }else{
            return c;
        }
    }
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();

    int ans = max(a, b, c);

    System.out.print("maximum of 3 no. is = "+ ans);
    }
}
