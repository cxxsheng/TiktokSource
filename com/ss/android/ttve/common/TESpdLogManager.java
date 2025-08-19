package com.ss.android.ttve.common;

/* loaded from: classes30.dex */
public final class TESpdLogManager {
    public static volatile TESpdLogManager LIZIZ;
    public final TESpdLogInvoker LIZ = new TESpdLogInvoker();

    /* loaded from: classes45.dex */
    public enum InfoLevel {
        LEVEL0,
        LEVEL1,
        LEVEL2,
        LEVEL3
    }

    public static TESpdLogManager LIZ() {
        if (LIZIZ == null) {
            synchronized (TESpdLogManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TESpdLogManager();
                }
            }
        }
        return LIZIZ;
    }
}
