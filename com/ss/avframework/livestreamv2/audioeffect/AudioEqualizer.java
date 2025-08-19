package com.ss.avframework.livestreamv2.audioeffect;

import com.GlobalProxyLancet;

/* loaded from: classes8.dex */
public class AudioEqualizer {
    public long handle;
    public final int mChannels;

    private native long deleteInstance(long j);

    public static native void init(String str);

    public static native long newInstance(int i, int i2, String str);

    private native int process(long j, float[] fArr, float[] fArr2, int i, int i2);

    private native void updateParams(long j, String str);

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
        init(AudioEqualizer.class.getCanonicalName().replaceAll("\\.", "/"));
    }

    public void updateParams(EqualizerParams equalizerParams) {
        long j = this.handle;
        if (j != 0) {
            updateParams(j, equalizerParams.getParamsAsString());
        }
    }

    public AudioEqualizer(int i, int i2, EqualizerParams equalizerParams) {
        this.mChannels = i2;
        this.handle = newInstance(i, i2, equalizerParams.getParamsAsString());
    }

    public int process(float[] fArr, float[] fArr2, int i) {
        return process(this.handle, fArr, fArr2, i, this.mChannels);
    }
}
