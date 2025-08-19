package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class KeyFrameCalculator {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public KeyFrameCalculator() {
        this(NLEMediaPublicJniJNI.new_KeyFrameCalculator(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_KeyFrameCalculator(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public KeyFrameCalculator(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
