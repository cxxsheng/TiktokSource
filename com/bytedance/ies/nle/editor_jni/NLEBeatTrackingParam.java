package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEBeatTrackingParam {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEBeatTrackingParam() {
        this(NLEMediaJniJNI.new_NLEBeatTrackingParam(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEBeatTrackingParam(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEBeatTrackingParam(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
