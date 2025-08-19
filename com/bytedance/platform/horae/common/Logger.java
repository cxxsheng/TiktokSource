package com.bytedance.platform.horae.common;

import X.C654002a7;

/* loaded from: classes.dex */
public final class Logger {
    public static final Level LIZ = Level.INFO;
    public static final C654002a7 LIZIZ = new Object() { // from class: X.02a7
    };

    public enum Level {
        DEBUG,
        INFO,
        WARNING,
        ERROR,
        NONE
    }

    public static void LIZ() {
        LIZIZ(Level.ERROR);
    }

    public static void LIZIZ(Level level) {
        if (level.ordinal() >= LIZ.ordinal()) {
            LIZIZ.getClass();
        }
    }
}
