package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLENewTextTemplateUtil {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLENewTextTemplateUtil() {
        this(NLEEditorJniJNI.new_NLENewTextTemplateUtil(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLENewTextTemplateUtil(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLENewTextTemplateUtil(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
