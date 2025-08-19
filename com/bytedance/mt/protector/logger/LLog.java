package com.bytedance.mt.protector.logger;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes41.dex */
public final class LLog {
    public static final /* synthetic */ int LIZ = 0;

    private final native void nativePrintCompleteLog(String str, String str2);

    static {
        new LLog();
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        new Object() { // from class: X.19w3
        };
        System.getProperty("line.separator");
    }
}
