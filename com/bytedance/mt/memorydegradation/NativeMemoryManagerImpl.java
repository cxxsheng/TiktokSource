package com.bytedance.mt.memorydegradation;

import X.AbstractC1275720jC3;
import com.GlobalProxyLancet;

/* loaded from: classes21.dex */
public class NativeMemoryManagerImpl extends AbstractC1275720jC3 {
    public static boolean LIZIZ;
    public long LIZ;

    private native long allocateMemory(long j);

    private native void freeMemory(long j);

    public static synchronized void LIZIZ() {
        if (LIZIZ) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("memorydegradation");
        LIZIZ = true;
    }

    @Override // X.AbstractC1275720jC3
    public final synchronized void LIZ(long j) {
        LIZIZ();
        if (this.LIZ != 0) {
            return;
        }
        if (j <= 0) {
            return;
        }
        long jAllocateMemory = allocateMemory(j);
        if (jAllocateMemory > 0) {
            this.LIZ = jAllocateMemory;
            return;
        }
        throw new MemoryAllocateException(String.format("size(%s):allocate native memory fail", Long.valueOf(j)));
    }
}
