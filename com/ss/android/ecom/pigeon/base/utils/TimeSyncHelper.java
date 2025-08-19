package com.ss.android.ecom.pigeon.base.utils;

import android.os.SystemClock;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;

/* loaded from: classes19.dex */
public final class TimeSyncHelper {
    public static final TimeSyncHelper INSTANCE = new TimeSyncHelper();
    public static volatile long LIZ;
    public static int LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;

    public final long getServerTime() {
        return System.currentTimeMillis() + LIZLLL;
    }

    public final void fillData(final long j, final long j2, final long j3, final long j4) {
        if (j4 - j > 2000) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime > LIZ + 10000) {
            LIZ = jElapsedRealtime;
            ThreadUtilsKt.LIZ(new Runnable() { // from class: X.0eeA
                @Override // java.lang.Runnable
                public final void run() {
                    long j5 = j4;
                    long j6 = j;
                    long j7 = j3;
                    long j8 = j2;
                    long j9 = j8 - (j6 + (((j5 - j6) - (j7 - j8)) / 2));
                    if (TimeSyncHelper.LIZIZ < 0) {
                        TimeSyncHelper.LIZIZ = 0;
                        TimeSyncHelper.LIZJ = 0L;
                    }
                    int i = TimeSyncHelper.LIZIZ;
                    int i2 = i + 1;
                    TimeSyncHelper.LIZLLL = j9;
                    long j10 = i2;
                    TimeSyncHelper.LIZJ = ((TimeSyncHelper.LIZJ / j10) * i) + (j9 / j10);
                    TimeSyncHelper.LIZIZ = i2;
                }
            }, true);
        }
    }
}
