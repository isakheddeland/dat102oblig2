package Oppgave1;

import java.util.Random;

public class Sortering {
    public static void main(String[] args) {

        int n = 150000;

        Integer[] a = new Integer[n];
        Random random = new Random();


        for (int i = 0; i < n; i++) {
            a[i] = random.nextInt(n);
        }

        long start = System.currentTimeMillis();


        for (int i = a.length - 1; i > 0; i--) {
            if (a[i].compareTo(a[i - 1]) < 0) {
                int temp = a[i];
                a[i] = a[i - 1];
                a[i - 1] = temp;
            }
        }

        int i;
        for (i = 1; i < a.length - 1; i += 2) {
            int x = a[i];
            int y;

            if(i + 1 < a.length) {
                y = a[i + 1];
            } else {
                y = x;
            }

            int min, max;
            if(x <= y){
                min = x;
                max = y;
            }else {
                min = y;
                max = x;
            }

            int j = i - 1;

            while(j >= 0 && max < a[j]) {
                a[j + 2] = a[j];
                j--;
            }
            a[j + 2] = max;

            while(j >= 0 && min < a[j]){
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = min;
        }

        if(i == a.length - 1){
            int siste = a[a.length - 1];
            int j = a.length - 2;
            while (j >= 0 && siste < a[j]){
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = siste;
        }

        long end = System.currentTimeMillis();
        System.out.println("Tid: " + (end - start) + " ms");
    }
}
