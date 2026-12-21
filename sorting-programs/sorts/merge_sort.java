package sorts;

import java.util.*;

public class merge_sort{
    private static void merge(int[] a, int[] b, int low, int mid, int high){
        System.arraycopy(a, low, b, low, high-low+1);

        int i=low, j=mid+1, k=low;

        while(i<=mid && j<=high){
            a[k++]=(b[i]<=b[j] ? b[i++] : b[j++]);
        }

        while(i<=mid) a[k++]=b[i++];
        while(j<=high) a[k++]=b[j++];
    }

    private static void mergeSort(int[] a, int[] b, int low, int high){
        if(low>=high) return;

        int mid=low+(high-low)/2;

        mergeSort(a, b, low, mid);
        mergeSort(a, b, mid+1, high);
        merge(a, b, low, mid, high);
    }

    private static void ms(int[] arr, int n){
        if(n<2) return;

        mergeSort(arr, new int[n], 0, n-1);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        ms(arr,n);

        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}