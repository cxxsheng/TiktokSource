package com.bytedance.ies.tools.prefetch;

import X.C617802Mj;

/* loaded from: classes.dex */
public interface IPrefetchLogger {
    public static final C617802Mj Companion = new Object() { // from class: X.02Mj
    };

    void onLog(int i, String str);

    void onLog(int i, String str, Throwable th);
}
