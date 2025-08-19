package com.bytedance.ug.sdk.luckydog.api.time;

import java.util.concurrent.TimeUnit;

/* loaded from: classes19.dex */
public class TimeJumpEvent {
    public static final long LIZ = TimeUnit.MINUTES.toMillis(1);
    public static long LIZIZ = 0;
    public static long LIZJ = 0;
    public final long intervalDiff;

    public TimeJumpEvent(long j) {
        this.intervalDiff = j;
    }
}
