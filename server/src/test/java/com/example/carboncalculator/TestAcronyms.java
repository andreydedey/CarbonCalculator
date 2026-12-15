package com.example.carboncalculator;

import java.util.UUID;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Unique institution acronyms for tests. The column holds 20 characters, and prefix + System.nanoTime()
 * only fit where the clock value is short (Linux CI runners), not on macOS.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class TestAcronyms {

    public static String unique(String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8);
    }
}
