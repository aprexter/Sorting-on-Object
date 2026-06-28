package Sorting.BubbleSortOBject;

import java.util.Arrays;
import java.util.Comparator;

public class ObjectSorting {
    private static Book book;

    public static void main(String[] args) {
        Book ar[]=new Book[5];
        ar[0]=new Book(20,400,"C++");
        ar[1]=new Book(10,260,"Python");
        ar[2]=new Book(30,159,"Java");
        ar[3]=new Book(16,300,"Rust");
        ar[4]=new Book(24,250,"Javascript");
        Arrays.sort(ar);
        for (Book book : ar) {
            System.out.println(book.Price + " " + book.Pages + " " +book.Name);
        }
        System.out.println(ar[0].Price);
        BookCom com= new BookCom();
        Arrays.sort(ar,com);
        for (Book book : ar) {
            System.out.println(book.Price + " " + book.Pages + " " +book.Name);
        }
        int ab[][]={{2,8},{9,5},{1,7},{2,6},{3,5}};


        Arrays.sort(ab, (int a[], int b[]) -> Double.compare( a[0]*a[0] +a[1]*a[1] , b[0]*b[0] +b[1]*b[1]));
        for (int[] ints : ab) {

                System.out.println(ints[0] + " " + ints[1]);

        }


    }
}
