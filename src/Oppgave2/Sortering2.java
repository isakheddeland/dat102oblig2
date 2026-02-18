package Oppgave2;

import java.util.Random;

public class Sortering2 {


    public static void insertionSort(Integer[] a) {
        for (int i = 1; i < a.length; i++) {
            int temp = a[i];
            int j = i - 1;

            while (j >= 0 && temp < a[j]) {
                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] = temp;
        }

    }


    public static void selectionSort(Integer[] a) {
        for (int i = 0; i < a.length; i++) {

            int minIndex = i;

            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }

            }

            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;

        }
    }

    public static void quickSort(Integer[] a) {
        quickSort(a, 0, a.length - 1);
    }

    private static void quickSort(Integer[] a, int left, int right){
        if(left < right){
            int pivotIndex = partition(a, left, right);

            quickSort(a, left, pivotIndex - 1);
            quickSort(a, pivotIndex + 1, right);
        }
    }

    private static int partition(Integer[] a, int left, int right){
        int pivot = a[right];
        int i = left - 1;

        for(int j = left; j < right; j++){
            if(a[j] <= pivot){
                i++;

                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
        int temp = a[i + 1];
        a[i + 1] = a[right];
        a[right] = temp;

        return i + 1;
    }

    public static void mergeSort(Integer[] a) {
        if (a.length <= 1) {
            return;
        }
        mergeSort(a, 0, a.length - 1);
    }

    private static void mergeSort(Integer[] a, int left, int right){
        if(left < right){
            int mid = (left + right) / 2;

            mergeSort(a, left, mid);
            mergeSort(a, mid + 1, right);

            merge(a, left, mid, right);
        }
    }

    private static void merge(Integer[] a, int left, int mid, int right){
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = a[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = a[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = left;

        while(i < n1 && j < n2){
            if(L[i] <= R[j]){
                a[k++] = L[i++];
            }else{
                a[k++] = R[j++];
            }
        }

        while(i < n1){
            a[k++] = L[i++];
        }
        while(j < n2){
            a[k++] = R[j++];
        }
    }





}
