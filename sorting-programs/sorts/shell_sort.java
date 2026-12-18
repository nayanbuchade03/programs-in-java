package sorts;

import java.util.*;

public class shell_sort{
    private static void shel_sort(int[] a){
        int n=a.length;
        for(int gap=n/2; gap>0; gap/=2){
            for(int i=gap;i<n;i++){
                int key=a[i];
                int j=i;
                while(j>=gap && a[j-gap]>key){
                    a[j]=a[j-gap];
                    j-=gap;
                }
                a[j]=key;
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        int[] a= new int[n];

        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        shel_sort(a);

        for(int i:a){
            System.out.print(i+" ");
        }
    }
}