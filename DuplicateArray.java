import java.util.Scanner;

public class DuplicateArray {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    int[] arr= new int[n];

    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }

    int[] unique = new int[n];

    int size = 0;


    for(int i=0;i<n;i++){

         boolean exists = false;
            for(int j = 0; j < size; j++){

                if(arr[i] == unique[j]){
                    exists = true;
                    break;
                }
            }
            if(!exists){
                unique[size] = arr[i];
                size++;
            }
    }

    for(int i=0;i<size;i++){
        System.out.print(unique[i]+" ");
    }
    }
}
