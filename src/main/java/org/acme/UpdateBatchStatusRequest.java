package org.acme;

public record UpdateBatchStatusRequest(
    String projectCode,
    String status
) {}