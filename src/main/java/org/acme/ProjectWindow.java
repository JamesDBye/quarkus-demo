package org.acme;

import java.time.LocalDate;

public record ProjectWindow(
        String projectCode,
        LocalDate startDate,
        LocalDate endDate
) {}