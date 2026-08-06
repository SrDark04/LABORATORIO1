package edu.eci.arsw.blacklistvalidator;

import java.util.*;
import edu.eci.arsw.spamkeywordsdatasource.*;

public class SearchThread extends Thread {
    private int startLimit;
    private int endLimit;
    private String ip;
    private LinkedList<Integer> blackListOcurrences;
    private int occurrencesCount;

    public SearchThread(int startLimit, int endLimit, String ip) {
        this.startLimit = startLimit;
        this.endLimit = endLimit;
        this.ip = ip;
        this.blackListOcurrences = new LinkedList<>();
        this.occurrencesCount = 0;
    }

    @Override
    public void run() {

        HostBlacklistsDataSourceFacade skds = HostBlacklistsDataSourceFacade.getInstance();

        for (int i = startLimit; i < endLimit; i++) {
            if (skds.isInBlackListServer(i, ip)) {
                blackListOcurrences.add(i);
                occurrencesCount++;
            }
        }
    }

    public int getOcurrencesCount() {
        return occurrencesCount;
    }

    public LinkedList<Integer> getBlackListOcurrences() {
        return blackListOcurrences;
    }

}
