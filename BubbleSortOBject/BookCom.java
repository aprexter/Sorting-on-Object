package Sorting.BubbleSortOBject;

import java.util.Comparator;

public class BookCom implements Comparator<Book> {

    @Override
    public int compare(Book o1, Book o2) {

        return o1.Price - o2.Price;
    }
}
