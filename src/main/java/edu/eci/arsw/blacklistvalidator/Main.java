/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.blacklistvalidator;

import java.util.List;

public class Main {

    public static void main(String a[]) {
        System.out.println("Núcleos disponibles: " + Runtime.getRuntime().availableProcessors());

        int[] valoresN = {12, 24, 200, 500};
        String ip = "200.24.34.55"; 

        for (int n : valoresN) {
            HostBlackListsValidator hblv = new HostBlackListsValidator();

            long inicio = System.nanoTime();
            List<Integer> blackListOcurrences = hblv.checkHost(ip, n);
            long fin = System.nanoTime();

            System.out.println("N=" + n + " -> tiempo: " + (fin - inicio) / 1_000_000 + " ms"
                    + blackListOcurrences.size());
        }
    }
}
