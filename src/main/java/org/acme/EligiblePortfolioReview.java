package org.acme;

public record EligiblePortfolioReview(
        String productType,
        Integer portfoliosAdded,
        Long totalElectedAmount
) {}
