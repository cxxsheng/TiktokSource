package com.ttreader.tttext.dyreader;

import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class TTTextLayout {
    public final long LIZ = CreateInstance();

    public static native void nativeInitialCache();

    public native long CreateInstance();

    public native long CreateRegion(long j, float f, float f2);

    public native void DestroyInstance(long j);

    public native int[] Layout(long j, long j2, long j3, int i, int i2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("tttext_dyreader");
        nativeInitialCache();
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.LIZ;
        if (j != 0) {
            DestroyInstance(j);
        }
    }
}
