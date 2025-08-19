package com.mammon.audiosdk.audiometrics;

import com.GlobalProxyLancet;

/* loaded from: classes50.dex */
public class AudioMetricsLite {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("audioeffect");
    }

    public String get_result() {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_get_result__SWIG_1(this.swigCPtr, this);
    }

    public int init() {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_init(this.swigCPtr, this);
    }

    public int process_tail() {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_process_tail(this.swigCPtr, this);
    }

    public void release() {
        AduioMetricLiteModuleJNI.AudioMetricsLite_release(this.swigCPtr, this);
    }

    public int reset() {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_reset(this.swigCPtr, this);
    }

    public String version() {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_version(this.swigCPtr, this);
    }

    public AudioMetricsLite() {
        this(AduioMetricLiteModuleJNI.new_AudioMetricsLite(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                AduioMetricLiteModuleJNI.delete_AudioMetricsLite(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(AudioMetricsLite audioMetricsLite) {
        if (audioMetricsLite == null) {
            return 0L;
        }
        return audioMetricsLite.swigCPtr;
    }

    public int prepare(String str) {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_prepare(this.swigCPtr, this, str);
    }

    public String get_result(int i) {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_get_result__SWIG_0(this.swigCPtr, this, i);
    }

    public static long swigRelease(AudioMetricsLite audioMetricsLite) {
        if (audioMetricsLite != null) {
            if (audioMetricsLite.swigCMemOwn) {
                long j = audioMetricsLite.swigCPtr;
                audioMetricsLite.swigCMemOwn = false;
                audioMetricsLite.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public AudioMetricsLite(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int process(float[] fArr, int i, int i2) {
        return AduioMetricLiteModuleJNI.AudioMetricsLite_process__SWIG_1(this.swigCPtr, this, fArr, i, i2);
    }
}
