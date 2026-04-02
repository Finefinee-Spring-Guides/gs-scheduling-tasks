package org.example.gsschedulingtasks;

import org.awaitility.Awaitility;
import org.awaitility.Durations;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import static org.mockito.Mockito.*;

@SpringBootTest
public class TomorrowScheduledTasksTest {

    @MockitoSpyBean
    DawnScheduledTasks tasks;

    @Test
    public void reportCurrentTime() {
        Awaitility.await().atMost(Durations.TEN_SECONDS).untilAsserted(() -> {
            verify(tasks, times(0)).reportCurrentTime();
        });
    }
}
