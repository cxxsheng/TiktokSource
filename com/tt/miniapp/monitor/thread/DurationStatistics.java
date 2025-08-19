package com.tt.miniapp.monitor.thread;

/* loaded from: classes48.dex */
public final class DurationStatistics {
    public volatile long executeCount;
    public volatile long executeDurationUs;
    public volatile long scheduleCount;
    public volatile long scheduleDurationUs;

    public final long getExecuteCount() {
        return this.executeCount;
    }

    public final long getExecuteDurationUs() {
        return this.executeDurationUs;
    }

    public final long getScheduleCount() {
        return this.scheduleCount;
    }

    public final long getScheduleDurationUs() {
        return this.scheduleDurationUs;
    }

    public final synchronized void clear() {
        this.scheduleCount = 0L;
        this.executeCount = 0L;
        this.scheduleDurationUs = 0L;
        this.executeDurationUs = 0L;
    }

    public final synchronized DurationStatistics snap() {
        DurationStatistics durationStatistics;
        durationStatistics = new DurationStatistics();
        durationStatistics.scheduleCount = this.scheduleCount;
        durationStatistics.executeCount = this.executeCount;
        durationStatistics.executeDurationUs = this.executeDurationUs;
        durationStatistics.scheduleDurationUs = this.scheduleDurationUs;
        return durationStatistics;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x000c, B:8:0x0026), top: B:14:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void updateOnce(long r12, long r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            r9 = 0
            int r0 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            r4 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r6 = 1
            if (r0 < 0) goto L22
            long r0 = r11.scheduleCount     // Catch: java.lang.Throwable -> L3c
            long r0 = r0 + r6
            r11.scheduleCount = r0     // Catch: java.lang.Throwable -> L3c
            long r1 = r11.scheduleCount     // Catch: java.lang.Throwable -> L3c
            float r0 = (float) r1     // Catch: java.lang.Throwable -> L3c
            float r5 = r8 / r0
            long r2 = r11.scheduleDurationUs     // Catch: java.lang.Throwable -> L3c
            float r1 = (float) r2     // Catch: java.lang.Throwable -> L3c
            float r0 = (float) r4     // Catch: java.lang.Throwable -> L3c
            float r0 = r0 - r5
            float r1 = r1 * r0
            float r0 = (float) r12     // Catch: java.lang.Throwable -> L3c
            float r0 = r0 * r5
            float r1 = r1 + r0
            long r0 = (long) r1     // Catch: java.lang.Throwable -> L3c
            r11.scheduleDurationUs = r0     // Catch: java.lang.Throwable -> L3c
        L22:
            int r0 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r0 < 0) goto L3f
            long r0 = r11.executeCount     // Catch: java.lang.Throwable -> L3c
            long r0 = r0 + r6
            r11.executeCount = r0     // Catch: java.lang.Throwable -> L3c
            long r1 = r11.executeCount     // Catch: java.lang.Throwable -> L3c
            float r0 = (float) r1     // Catch: java.lang.Throwable -> L3c
            float r8 = r8 / r0
            long r2 = r11.executeDurationUs     // Catch: java.lang.Throwable -> L3c
            float r1 = (float) r2     // Catch: java.lang.Throwable -> L3c
            float r0 = (float) r4     // Catch: java.lang.Throwable -> L3c
            float r0 = r0 - r8
            float r1 = r1 * r0
            float r0 = (float) r14     // Catch: java.lang.Throwable -> L3c
            float r0 = r0 * r8
            float r1 = r1 + r0
            long r0 = (long) r1     // Catch: java.lang.Throwable -> L3c
            r11.executeDurationUs = r0     // Catch: java.lang.Throwable -> L3c
            goto L3f
        L3c:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        L3f:
            monitor-exit(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.monitor.thread.DurationStatistics.updateOnce(long, long):void");
    }
}
