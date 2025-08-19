package com.ss.android.ml;

import java.util.HashMap;

/* loaded from: classes36.dex */
public class MLMonitorFactory {
    public static final HashMap<String, MLMonitor> LIZ = new HashMap<>();

    public static MLMonitor get(String str) {
        return LIZ.get(str);
    }
}
