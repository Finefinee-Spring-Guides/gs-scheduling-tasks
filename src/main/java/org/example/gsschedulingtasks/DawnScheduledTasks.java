package org.example.gsschedulingtasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DawnScheduledTasks extends Tasks {

    @Override
    @Scheduled(cron = "0 0 2 * * *")
    public void reportCurrentTime() {
        super.reportCurrentTime();
    }
}
