package com.vtallen.hytalelogger;

import com.hypixel.hytale.logger.backend.HytaleLoggerBackend;
import com.vtallen.interfaces.ILogParserBackend;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.LogRecord;

import static java.util.concurrent.Executors.newThreadPerTaskExecutor;

public class HytaleLogAggregator {
    private static final CopyOnWriteArrayList<LogRecord> logBuffer = new CopyOnWriteArrayList<>();

    private static final ExecutorService threadPool = Executors.newVirtualThreadPerTaskExecutor();;

    // The code responsible for extracting data from logs
    private static final ILogParserBackend backend = new RegexLogParserBackend();

    public static void start() {
        HytaleLoggerBackend.subscribe(logBuffer);

        threadPool.submit(() -> {
            while (true) {
                if (!logBuffer.isEmpty()) {
                    for (LogRecord record : logBuffer) {
                        // Send the log to the executor pool / backend
                        backend.submit(record);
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