package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLETimeRange {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLETimeRange() {
        this(NLEMediaJniJNI.new_NLETimeRange(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLETimeRange(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLETimeRange(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
