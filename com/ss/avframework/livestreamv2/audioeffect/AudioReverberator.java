package com.ss.avframework.livestreamv2.audioeffect;

import com.GlobalProxyLancet;

/* loaded from: classes8.dex */
public class AudioReverberator {
    public long handle;
    public final int mChannels;
    public long stereoWiden;

    private native long deleteInstance(long j);

    private native long deleteStereoWiden(long j);

    public static native void init(String str);

    public static native long newInstance(int i, int i2, String str);

    public static native long newStereoWiden(int i, int i2);

    private native int process(long j, long j2, float[] fArr, float[] fArr2, int i, int i2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("audioeffect");
        init(AudioReverberator.class.getCanonicalName().replaceAll("\\.", "/"));
    }

    public void finalize() {
        if (this.handle != 0 || this.stereoWiden != 0) {
            release();
        }
    }

    public synchronized void release() {
        this.handle = 0L;
        deleteInstance(0L);
        this.stereoWiden = 0L;
        deleteStereoWiden(0L);
    }

    public AudioReverberator(int i, int i2, Reverb2Params reverb2Params) {
        this.mChannels = i2;
        this.handle = newInstance(i, i2, reverb2Params.getParamsAsString());
    }

    public int process(float[] fArr, float[] fArr2, int i) {
        return process(this.handle, this.stereoWiden, fArr, fArr2, i, this.mChannels);
    }

    public AudioReverberator(int i, int i2, Reverb2Params reverb2Params, int i3) {
        this.mChannels = i2;
        this.handle = newInstance(i, i2, reverb2Params.getParamsAsString());
        this.stereoWiden = newStereoWiden(i2, i3);
    }
}
