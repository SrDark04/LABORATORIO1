package edu.eci.arsw.blacklistvalidator;

import edu.eci.arsw.spamkeywordsdatasource.HostBlacklistsDataSourceFacade;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import org.junit.Test;
import static org.junit.Assert.*;

public class HostBlackListsValidatorTest {

    @Test
    public void shouldReportHostAsNotTrustworthyWhenFiveOccurrencesAreFound() {
        Logger logger = Logger.getLogger(HostBlacklistsDataSourceFacade.class.getName());
        List<String> messages = new ArrayList<>();
        Handler handler = new Handler() {
            @Override
            public void publish(LogRecord record) {
                messages.add(record.getMessage());
            }

            @Override
            public void flush() {
            }

            @Override
            public void close() {
            }
        };

        logger.addHandler(handler);

        try {
            HostBlackListsValidator validator = new HostBlackListsValidator();
            validator.checkHost("200.24.34.55", 5);

            assertTrue(messages.stream().anyMatch(message -> message.contains("Reported as NOT trustworthy")));
        } finally {
            logger.removeHandler(handler);
        }
    }
}
