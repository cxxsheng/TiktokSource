package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes47.dex */
public class NLEModelDownloaderParams {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEResourcesDAVJNI.delete_NLEModelDownloaderParams(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEModelDownloaderParams nLEModelDownloaderParams) {
        if (nLEModelDownloaderParams == null) {
            return 0L;
        }
        return nLEModelDownloaderParams.swigCPtr;
    }

    public final void LIZIZ(String str) {
        NLEResourcesDAVJNI.NLEModelDownloaderParams_channel_set(this.swigCPtr, this, str);
    }

    public final void LIZJ(String str) {
        NLEResourcesDAVJNI.NLEModelDownloaderParams_lokiAppId_set(this.swigCPtr, this, str);
    }

    public final void LIZLLL(String str) {
        NLEResourcesDAVJNI.NLEModelDownloaderParams_lokiAppVersion_set(this.swigCPtr, this, str);
    }

    public NLEModelDownloaderParams(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public NLEModelDownloaderParams(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(NLEResourcesDAVJNI.new_NLEModelDownloaderParams__SWIG_1(str, str2, str3, "0051d530508b11e9b441ed975323ebf8", "android", "https://effect.snssdk.com", str4, str5, str6, str7), true);
    }

    public NLEModelDownloaderParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this(NLEResourcesDAVJNI.new_NLEModelDownloaderParams__SWIG_3(str, str2, str3, "0051d530508b11e9b441ed975323ebf8", "android", str4, str5, "cn", "zh", str6, str7, str8, str9, str10, str11, str12, "720", true, "760.0.2.0"), true);
    }
}
