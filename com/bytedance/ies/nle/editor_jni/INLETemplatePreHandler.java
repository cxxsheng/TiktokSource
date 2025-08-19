package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class INLETemplatePreHandler {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public INLETemplatePreHandler() {
        this(NLETemplateJNI.new_INLETemplatePreHandler(), true);
        NLETemplateJNI.INLETemplatePreHandler_director_connect(this, this.swigCPtr, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_INLETemplatePreHandler(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZ(NLEModel nLEModel) {
        if (getClass() == INLETemplatePreHandler.class) {
            NLETemplateJNI.INLETemplatePreHandler_preHandle(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel);
        } else {
            NLETemplateJNI.INLETemplatePreHandler_preHandleSwigExplicitINLETemplatePreHandler(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel);
        }
    }

    public INLETemplatePreHandler(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
