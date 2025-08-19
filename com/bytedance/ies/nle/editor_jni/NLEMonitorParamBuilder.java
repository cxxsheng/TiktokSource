package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMonitorParamBuilder {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMonitorParamBuilder() {
        this(NLEEditorJniJNI.new_NLEMonitorParamBuilder(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEMonitorParamBuilder(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMonitorParamBuilder(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
