package com.ss.avframework.livestreamv2.audioeffect;

import com.GlobalProxyLancet;

/* loaded from: classes8.dex */
public class AudioEffectFilter {
    public long handle;

    private native long deleteInstance(long j);

    public static native void init(String str);

    public static native long newInstance(int i, int i2, int i3);

    public static native long newInstance2(int i, int i2, String str);

    private native int runImpl(long j, float[][] fArr, float[][] fArr2, int i);

    public void finalize() {
        if (this.handle != 0) {
            release();
        }
    }

    public synchronized void release() {
        this.handle = 0L;
        deleteInstance(0L);
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("audioeffect");
        init(AudioEffectFilter.class.getCanonicalName().replaceAll("\\.", "/"));
    }

    public AudioEffectFilter(int i, int i2, int i3) {
        this.handle = newInstance(i, i2, i3);
    }

    public int runImpl(float[][] fArr, float[][] fArr2, int i) {
        return runImpl(this.handle, fArr, fArr2, i);
    }

    public AudioEffectFilter(int i, int i2, AudioEffectParams audioEffectParams) {
        this.handle = newInstance2(i, i2, audioEffectParams.getParamsAsString());
    }
}
