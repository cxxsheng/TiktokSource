package com.bytedance.common.jato.memory.gcblocker;

import android.os.Build;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GcBlocker extends AbsGcBlocker {
    public static long HEAP_SIZE_LIMIT = 209715200;
    public static long MAX_HEAP_SIZE = 536870912;
    public final HashMap<String, Integer> mTokens = new HashMap<>();

    public static native int nativeCreateToken(boolean z);

    public static native void nativeReleaseToken(int i);

    public static native void nativeRequestBlockGc(long j);

    public static native void nativeSetHeapLimit(boolean z, int i);

    public static native void nativeSetIsSupportApex(boolean z);

    public static native void nativeSetMaxGcBlockTime(int i);

    public static native int nativeStartBlockGc(int i);

    public static native void nativeStopBlockGc(int i);

    public static boolean checkHeapSizeLimit() {
        if (HEAP_SIZE_LIMIT <= 0) {
            return true;
        }
        long j = Runtime.getRuntime().totalMemory();
        if ((Build.VERSION.SDK_INT >= 29 && j >= MAX_HEAP_SIZE) || j < HEAP_SIZE_LIMIT) {
            return true;
        }
        return false;
    }

    public static void setHeapSizeLimit(long j) {
        HEAP_SIZE_LIMIT = j;
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void setMaxGcBlockDuration(int i) {
        nativeSetMaxGcBlockTime(i);
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void requestBlockGc(long j) {
        if (checkHeapSizeLimit() && !this.mDisabled && j > 0 && j <= 5000) {
            nativeRequestBlockGc(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[Catch: all -> 0x0036, PHI: r1
      0x0027: PHI (r1v2 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v3 java.lang.Integer) binds: [B:9:0x0015, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0017, B:15:0x0034, B:12:0x0027, B:14:0x002d), top: B:21:0x000d }] */
    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startBlockGc(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = checkHeapSizeLimit()
            if (r0 == 0) goto L39
            boolean r0 = r3.mDisabled
            if (r0 != 0) goto L39
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r3.mTokens
            monitor-enter(r2)
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r3.mTokens     // Catch: java.lang.Throwable -> L36
            java.lang.Object r1 = r0.get(r4)     // Catch: java.lang.Throwable -> L36
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L36
            if (r1 != 0) goto L27
            r0 = 0
            int r0 = nativeCreateToken(r0)     // Catch: java.lang.Throwable -> L36
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L36
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r3.mTokens     // Catch: java.lang.Throwable -> L36
            r0.put(r4, r1)     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L34
        L27:
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L36
            if (r0 < 0) goto L34
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L36
            nativeStartBlockGc(r0)     // Catch: java.lang.Throwable -> L36
        L34:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            return
        L36:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            throw r0
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.memory.gcblocker.GcBlocker.startBlockGc(java.lang.String):void");
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void stopBlockGc(String str) {
        synchronized (this.mTokens) {
            Integer numRemove = this.mTokens.remove(str);
            if (numRemove != null && numRemove.intValue() >= 0) {
                nativeStopBlockGc(numRemove.intValue());
                nativeReleaseToken(numRemove.intValue());
            }
        }
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void setHeapLimit(boolean z, int i) {
        nativeSetHeapLimit(z, i);
    }

    public GcBlocker(int i, boolean z, int i2, boolean z2) {
        nativeSetIsSupportApex(z2);
        nativeSetMaxGcBlockTime(i);
        if (i2 > 0) {
            nativeSetHeapLimit(z, i2);
        }
    }
}
