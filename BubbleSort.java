package Sorting;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int a[]= {3,2,5,1,8,4,9,112,5,3,2};
        int n=a.length;
        for(int i=1;i<n;i++){
            for(int j=0;j<n-i;j++){
                if(a[j]>a[j+1]){
                   int  temp=a[j];
                   a[j]=a[j+1];
                   a[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
