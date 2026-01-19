package com.vtallen.configuration;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RootConfigFile(
        @JsonProperty("logaggregatoroptions") LogAggregatorOptions aggregatorOptions
) {
    public record LogAggregatorOptions(
            int rootLoggerDrainRate
    ) {}
}
