import java.util.*;
//n is length of the array
public class Tuf{
    static void selection_sort(int arr[],int n){
        for(int i=0; i<n-1; i++){
            int h=0;
            int min = arr[i];
            for(int j=i;j<n;j++){
                if (min>arr[j]){
                    min=arr[j];
                    h=j;
                }
            }
            int temp = arr[i];
            arr[i] = min;
            arr[h] = temp;
        }

        System.out.println("after selection_sort");
        for(int i = 0; i<n; i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array");
        int n= sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter your choice");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        selection_sort(arr,n);
    }
    }
