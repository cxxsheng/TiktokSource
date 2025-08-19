package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEModelExporterListenerParamBody {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final String LIZIZ() {
        return NLEMediaJniJNI.NLEModelExporterListenerParamBody_strParam_get(this.swigCPtr, this);
    }

    public NLEModelExporterListenerParamBody() {
        this(NLEMediaJniJNI.new_NLEModelExporterListenerParamBody(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEModelExporterListenerParamBody(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEModelExporterListenerParamBody nLEModelExporterListenerParamBody) {
        if (nLEModelExporterListenerParamBody == null) {
            return 0L;
        }
        return nLEModelExporterListenerParamBody.swigCPtr;
    }

    public NLEModelExporterListenerParamBody(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
