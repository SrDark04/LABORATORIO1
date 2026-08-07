/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.threads;

/**
 *
 * @author hcadavid
 */
public class CountThreadsMain {

    private static final int A = 0;
    private static final int B = 300;
    private static int residuo = 0;
    private static int increase = 0;
    private static int min = 0;

    public static void main(String a[]) {

        counterVariables(A, B);

        CountThread t1 = new CountThread(min, min + increase);
        CountThread t2 = new CountThread(min + increase, min + 2 * increase);
        CountThread t3 = new CountThread(min + 2 * increase, min + (3 * increase) + residuo);

        t1.start();
        t2.start();
        t3.start();

        t1.run();
        t2.run();
        t3.run();

    }

    public static void counterVariables(int A, int B) {
        if (A < B) {
            int limit = (B - A);
            min = A;
            increase = limit / 3;
            residuo = (limit % 3) + 1;

        } else if (A > B) {
            int limit = (A - B);
            min = B;
            increase = limit / 3;
            residuo = (limit % 3) + 1;
        }
    }
}
