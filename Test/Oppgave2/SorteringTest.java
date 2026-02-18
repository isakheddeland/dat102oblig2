package Oppgave2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class SorteringTest {
    @Test
    public void testInsertionSort(){
        Integer[] a = {5, 3, 8, 1, 2, 9, 4, 7, 6, 0};
        Sortering2.insertionSort(a);
        assertTrue(erSortert(a));
    }

    @Test
    public void testSelectionSort(){
        Integer[] a = {5, 3, 8, 1, 2, 9, 4, 7, 6, 0};
        Sortering2.selectionSort(a);
        assertTrue(erSortert(a));
    }

    @Test
    public void testQuickSort(){
        Integer[] a = {5,3,8,1,2,9,4,7,6,0};
        Sortering2.quickSort(a);
        assertTrue(erSortert(a));
    }

    @Test
    public void testMergeSort(){
        Integer[] a = {5,3,8,1,2,9,4,7,6,0};
        Sortering2.mergeSort(a);
        assertTrue(erSortert(a));
    }

    private boolean erSortert(Integer[] a){
        for (int i = 1; i < a.length; i++){
            if (a[i] < a[i-1]){
                return false;
            }
        }
        return true;
    }
}
