package sorts;

import java.util.*;

public class bubble_sort{
    private static void swap(int[] a, int i, int j){
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;
    }
    private static void bub_sort(int[] a){
        int n=a.length;
        for(int i=0;i<n;i++){
            boolean swapped=false;
            for(int j=0;j<n-1-i;j++){
                if(a[j]>a[j+1]) swap(a, j, j+1);
                swapped=true;
            }
            if(!swapped) break;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        bub_sort(a);

        for(int i:a){
            System.out.print(i+" ");
        }
    }
}