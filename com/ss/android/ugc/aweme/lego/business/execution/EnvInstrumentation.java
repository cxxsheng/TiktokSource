package com.ss.android.ugc.aweme.lego.business.execution;

import com.ss.android.ugc.aweme.lego.component.LegoConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public final class EnvInstrumentation {
    public static volatile LegoConfig config;
    public static int recordLevel;
    public static long recordTime;
    public static final EnvInstrumentation INSTANCE = new EnvInstrumentation();
    public static final AtomicBoolean refreshLock = new AtomicBoolean(false);

    public final LegoConfig getConfig() {
        return config;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getRunningLevel() {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.lego.experiment.EnvExperiment r10 = com.ss.android.ugc.aweme.lego.experiment.EnvExperiment.INSTANCE
            boolean r0 = r10.getEnable()
            r7 = 0
            if (r0 != 0) goto La
            return r7
        La:
            java.util.concurrent.atomic.AtomicBoolean r6 = com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.refreshLock
            r5 = 1
            boolean r0 = r6.compareAndSet(r7, r5)
            if (r0 == 0) goto L5c
            long r3 = r10.getInterval()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2f
            long r8 = android.os.SystemClock.uptimeMillis()
            long r0 = com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.recordTime
            long r3 = r8 - r0
            long r1 = r10.getInterval()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L59
            com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.recordTime = r8
        L2f:
            com.ss.android.ugc.aweme.lego.Lego r8 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
            r8.isDebug()
            com.ss.android.ugc.aweme.lego.component.LegoConfig r2 = com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.config
            if (r2 == 0) goto L6b
            int r1 = r2.getRunningThreadCount()
            boolean r0 = r10.getCountPending()
            if (r0 == 0) goto L69
            int r0 = r2.getPendingThreadCount()
        L46:
            int r1 = r1 + r0
            r8.isDebug()
            long r3 = (long) r1
            long r1 = r10.getHighThreadCount()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5f
            r0 = -1
        L54:
            com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.recordLevel = r0
            r8.isDebug()
        L59:
            r6.compareAndSet(r5, r7)
        L5c:
            int r0 = com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.recordLevel
            return r0
        L5f:
            long r1 = r10.getNormalThreadCount()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L6b
            r0 = 1
            goto L54
        L69:
            r0 = 0
            goto L46
        L6b:
            r0 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation.getRunningLevel():int");
    }

    public final void setConfig(LegoConfig legoConfig) {
        config = legoConfig;
    }
}
