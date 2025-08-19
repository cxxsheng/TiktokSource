package com.ttnet.org.chromium.base;

import android.os.SystemClock;

/* loaded from: classes48.dex */
public class TimeUtils {
    public static FakeClock sFakeClock;

    public interface FakeClock {
        long currentThreadTimeMillis();

        long currentTimeMillis();

        long elapsedRealtimeNanos();

        long uptimeMillis();
    }

    public static class CurrentThreadTimeMillisTimer {
        public final long mStart = TimeUtils.currentThreadTimeMillis();

        public long getElapsedMillis() {
            return TimeUtils.currentThreadTimeMillis() - this.mStart;
        }
    }

    public static class ElapsedRealtimeMillisTimer {
        public final long mStart = TimeUtils.elapsedRealtimeMillis();

        public long getElapsedMillis() {
            return TimeUtils.elapsedRealtimeMillis() - this.mStart;
        }
    }

    public static class ElapsedRealtimeNanosTimer {
        public final long mStart = TimeUtils.elapsedRealtimeNanos();

        public long getElapsedNanos() {
            return TimeUtils.elapsedRealtimeNanos() - this.mStart;
        }
    }

    public static class UptimeMillisTimer {
        public final long mStart = TimeUtils.uptimeMillis();

        public long getElapsedMillis() {
            return TimeUtils.uptimeMillis() - this.mStart;
        }
    }

    public static long currentThreadTimeMillis() {
        FakeClock fakeClock = sFakeClock;
        if (fakeClock != null) {
            return fakeClock.currentThreadTimeMillis();
        }
        return SystemClock.currentThreadTimeMillis();
    }

    public static long currentTimeMillis() {
        FakeClock fakeClock = sFakeClock;
        if (fakeClock != null) {
            return fakeClock.currentTimeMillis();
        }
        return System.currentTimeMillis();
    }

    public static long elapsedRealtimeNanos() {
        FakeClock fakeClock = sFakeClock;
        if (fakeClock != null) {
            return fakeClock.elapsedRealtimeNanos();
        }
        return SystemClock.elapsedRealtimeNanos();
    }

    public static long uptimeMillis() {
        FakeClock fakeClock = sFakeClock;
        if (fakeClock != null) {
            return fakeClock.uptimeMillis();
        }
        return SystemClock.uptimeMillis();
    }

    public static long elapsedRealtimeMillis() {
        FakeClock fakeClock = sFakeClock;
        if (fakeClock != null) {
            return fakeClock.elapsedRealtimeNanos() / 1000000;
        }
        return SystemClock.elapsedRealtime();
    }
}
