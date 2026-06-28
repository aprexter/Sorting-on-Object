package Sorting.BubbleSortOBject;

import javax.swing.plaf.PanelUI;
import java.util.Comparator;

public class Book implements Comparable<Book> {
    int Price;
    int Pages;
    String Name;
    Book(int Price,int Pages,String Name){
        this.Price=Price;
        this.Name=Name;
        this.Pages=Pages;
    }

    @Override
    public int compareTo(Book o2) {
        return this.Pages -o2.Pages;
    }
}

