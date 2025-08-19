package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETemplateMattingService extends INLETemplateMattingService {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingService
    public final void finalize() {
        LIZIZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingService
    public final boolean LIZ() {
        return NLETemplateJNI.NLETemplateMattingService_cancel(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingService
    public final boolean LIZJ() {
        return NLETemplateJNI.NLETemplateMattingService_start(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingService
    public final synchronized void LIZIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLETemplateJNI.delete_NLETemplateMattingService(j);
            }
            this.swigCPtr = 0L;
        }
        super.LIZIZ();
    }

    public NLETemplateMattingService(long j, boolean z) {
        super(NLETemplateJNI.NLETemplateMattingService_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }

    public NLETemplateMattingService(NLETemplateModel nLETemplateModel, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback) {
        this(NLETemplateJNI.new_NLETemplateMattingService(NLETemplateModel.LJL(nLETemplateModel), nLETemplateModel, "", "", INLETemplateMattingServiceCallback.getCPtr(iNLETemplateMattingServiceCallback), iNLETemplateMattingServiceCallback), true);
    }
}
