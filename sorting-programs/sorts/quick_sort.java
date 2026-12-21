package sorts;

import java.util.*;

public class quick_sort{
    private static final Random rng=new Random();

    public static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public static int partition(int[] arr, int low, int high){
        swap(arr, low+rng.nextInt(high-low+1), high);       // taking random because, pivot should not be the last index element always
        int pivot=arr[high];

        int p=low;

        for(int i=low; i<high;i++){
            if(arr[i]<pivot){
                swap(arr, p, i);
                p++;
            }
        }
        swap(arr, p, high);
        return p;
    }

    public static void quickSort(int[] arr, int low, int high){
        if(low>=high) return;

        int p=partition(arr, low, high);
        quickSort(arr, low, p-1);
        quickSort(arr, p+1, high);
    }

    public static void qs(int[] arr, int n){
        quickSort(arr, 0, n-1);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        qs(arr, n);

        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}