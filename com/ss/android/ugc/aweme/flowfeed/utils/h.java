package com.ss.android.ugc.aweme.flowfeed.utils;

import android.os.SystemClock;

/* loaded from: classes45.dex */
public final class h {
    public static long LIZ;

    public static boolean LIZ() {
        if (SystemClock.elapsedRealtime() - LIZ < 1000) {
            return false;
        }
        LIZ = SystemClock.elapsedRealtime();
        return true;
    }
}
