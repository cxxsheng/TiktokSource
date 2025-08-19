package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESizeUtils {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLESizeUtils() {
        this(NLEEditorJniJNI.new_NLESizeUtils(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLESizeUtils(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLESizeUtils(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
