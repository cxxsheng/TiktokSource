package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLENewEffectProtocolUtil {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLENewEffectProtocolUtil() {
        this(NLEEditorJniJNI.new_NLENewEffectProtocolUtil(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLENewEffectProtocolUtil(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLENewEffectProtocolUtil(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
