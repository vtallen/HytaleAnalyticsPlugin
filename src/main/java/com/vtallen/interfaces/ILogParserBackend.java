package com.vtallen.interfaces;

import java.util.logging.LogRecord;

public interface ILogParserBackend {
    void submit(LogRecord record);
}
