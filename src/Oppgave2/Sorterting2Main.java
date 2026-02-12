package Oppgave2;

import java.util.Random;

public class Sorterting2Main {
    public static void main(String[] args) {

        Sortering2 sorter = new Sortering2();
        Random random = new Random();

        int[] nValues = {32000, 64000, 120000};

        for(int n : nValues){
            Integer[] original = new Integer[n];
            for (int i = 0; i < n; i++) {
                original[i] = random.nextInt();
            }

            Integer[] a1 = original.clone();
            Integer[] a2 = original.clone();
            Integer[] a3 = original.clone();
            Integer[] a4 = original.clone();

            System.out.println();
            System.out.println("N = " + n);
            System.out.println();

            //Insertion sort
            long start1 = System.currentTimeMillis();
            sorter.insertionSort(a1);
            long end1 = System.currentTimeMillis();
            long T1 = end1 - start1;

            double f1 = Math.pow(n, 2);
            double c1 = T1 / f1;

            System.out.println("Insertion sort: ");
            System.out.println("Målt tid: " + T1 + " ms");
            System.out.println("c = " + c1);
            System.out.println("Teoretisk tid: " + (c1 * f1) + " ms\n");


            //Selection sort
            long start2 = System.currentTimeMillis();
            sorter.selectionSort(a2);
            long end2 = System.currentTimeMillis();
            long T2 = end2 - start2;

            double f2 = Math.pow(n, 2);
            double c2 = T2 / f2;

            System.out.println("Selection sort: ");
            System.out.println("Målt tid: " + T2 + " ms");
            System.out.println("c = " + c2);
            System.out.println("Teoretisk tid: " + (c2 * f2) + " ms\n");


            //QuickSort
            long start3 = System.currentTimeMillis();
            sorter.quickSort(a3);
            long end3 = System.currentTimeMillis();
            long T3 = end3 - start3;

            double f3 = n * (Math.log(n) / Math.log(2));
            double c3 = T3 / f3;

            System.out.println("QuickSort: ");
            System.out.println("Målt tid: " + T3 + " ms");
            System.out.println("c = " + c3);
            System.out.println("Teoretisk tid: " + (c3 * f3) + " ms\n");


            //MergeSort
            long start4 = System.currentTimeMillis();
            sorter.mergeSort(a4);
            long end4 = System.currentTimeMillis();
            long T4 = end4 - start4;

            double f4 = n * (Math.log(n) / Math.log(2));
            double c4 = T4 / f4;

            System.out.println("MergeSort: ");
            System.out.println("Målt tid: " + T4 + " ms");
            System.out.println("c = " + c4);
            System.out.println("Teoretisk tid: " + (c4 * f4) + " ms\n");

            System.out.println("--------------------------------------");


        }



    }

}
