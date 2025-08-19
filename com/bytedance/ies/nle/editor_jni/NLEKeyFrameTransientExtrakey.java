package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEKeyFrameTransientExtrakey {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEKeyFrameTransientExtrakey() {
        this(NLEEditorJniJNI.new_NLEKeyFrameTransientExtrakey(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEKeyFrameTransientExtrakey(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEKeyFrameTransientExtrakey(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
