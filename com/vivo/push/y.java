package com.vivo.push;

import android.os.SystemClock;

/* loaded from: classes43.dex */
public final class y {
    public volatile long a = -1;

    public final synchronized boolean a() {
        boolean z;
        long j = this.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j != -1 && jElapsedRealtime > j && jElapsedRealtime < j + 2000) {
            z = true;
        } else {
            z = false;
        }
        this.a = SystemClock.elapsedRealtime();
        return z;
    }
}
