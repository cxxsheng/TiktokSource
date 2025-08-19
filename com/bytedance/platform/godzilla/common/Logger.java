package com.bytedance.platform.godzilla.common;

import X.C0IHY;

/* loaded from: classes3.dex */
public final class Logger {
    public static boolean LIZIZ;
    public static Level LIZ = Level.INFO;
    public static C0IHY LIZJ = new C0IHY() { // from class: X.0IHX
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
            LIZJ.getClass();
        }
    }
}
