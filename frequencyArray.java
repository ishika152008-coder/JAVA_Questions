import java.util.Scanner;

public class frequencyArray {
    public static void main(String[] args) {
      
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    int[] arr= new int[n];

    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }

    int search = sc.nextInt();

    int feq = 0;

    for(int i=0;i<n;i++){
        if(arr[i]==search){
            feq+=1;
        }
    }

    System.out.print("frequency = "+feq);

    }
}
