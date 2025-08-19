package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class INLETemplateMattingService {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public void finalize() {
        LIZIZ();
    }

    public boolean LIZ() {
        return NLETemplateJNI.INLETemplateMattingService_cancel(this.swigCPtr, this);
    }

    public boolean LIZJ() {
        return NLETemplateJNI.INLETemplateMattingService_start(this.swigCPtr, this);
    }

    public INLETemplateMattingService() {
        this(NLETemplateJNI.new_INLETemplateMattingService(), true);
        NLETemplateJNI.INLETemplateMattingService_director_connect(this, this.swigCPtr, true, true);
    }

    public synchronized void LIZIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLETemplateJNI.delete_INLETemplateMattingService(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public INLETemplateMattingService(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
