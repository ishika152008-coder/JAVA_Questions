import java.util.*;
class even{


    public static boolean  IsEven(int x){
        if(x%2==0){
            return true;
        }else{
            return false;
        }
    }


    public static void main(String[] args) {


    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();


    boolean ans = IsEven(n);

    if(ans){
        System.out.print("even");
    }else{
        System.out.print("odd");
    }

    
    }
}
