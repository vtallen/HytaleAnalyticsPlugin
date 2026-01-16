package com.vtallen.hytalelogger;

import com.hypixel.hytale.logger.backend.HytaleLoggerBackend;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.LogRecord;

public class HytaleLogInterceptor {
    private static final CopyOnWriteArrayList<LogRecord> logBuffer = new CopyOnWriteArrayList<>();

    public static void start() {
        HytaleLoggerBackend.subscribe(logBuffer);

        Thread.ofVirtual().start(() -> {
            while (true) {
                if (!logBuffer.isEmpty()) {
                    for (LogRecord record : logBuffer) {
                        processLog(record);
                        logBuffer.remove(record);
                    }
                }
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });
    }

    private static void processLog(LogRecord record) {
        System.out.println("Intercepted: " + record.getMessage());
    }
}