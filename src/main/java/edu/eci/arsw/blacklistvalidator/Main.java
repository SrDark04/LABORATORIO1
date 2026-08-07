/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.blacklistvalidator;

import java.util.List;

public class Main {

    public static void main(String a[]) {
        int cores = Runtime.getRuntime().availableProcessors();
        String ip = "202.24.34.55";
        int[] valoresN = { 1, cores, cores * 2, 50, 100 };

        System.out.println("Nucleos disponibles: " + cores);
        System.out.println("IP evaluada: " + ip);

        for (int n : valoresN) {
            HostBlackListsValidator validator = new HostBlackListsValidator();

            long inicio = System.nanoTime();
            List<Integer> blackListOcurrences = validator.checkHost(ip, n);
            long fin = System.nanoTime();

            System.out.println("N = " + n
                    + " | tiempo = " + ((fin - inicio) / 1_000_000.0) + " ms"
                    + " | ocurrencias = " + blackListOcurrences.size());
        }
    }
}
