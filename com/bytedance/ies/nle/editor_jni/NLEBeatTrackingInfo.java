package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEBeatTrackingInfo {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEBeatTrackingInfo() {
        this(NLEMediaJniJNI.new_NLEBeatTrackingInfo(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEBeatTrackingInfo(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEBeatTrackingInfo(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
