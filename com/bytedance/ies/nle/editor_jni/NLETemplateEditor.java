package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes11.dex */
public class NLETemplateEditor extends NLEEditor {
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEEditor
    public final void finalize() {
        LIZLLL();
    }

    public NLETemplateEditor() {
        this(NLETemplateJNI.new_NLETemplateEditor(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEEditor
    public final synchronized void LIZLLL() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLETemplateJNI.delete_NLETemplateEditor(j);
            }
            this.swigCPtr = 0L;
        }
        super.LIZLLL();
    }

    public NLETemplateEditor(long j, boolean z) {
        super(NLETemplateJNI.NLETemplateEditor_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }
}
