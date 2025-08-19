package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLERichTextShadow extends NLERichTextDeco {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERichTextShadow() {
        this(NLEEditorJniJNI.new_NLERichTextShadow(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERichTextShadow_clone = NLEEditorJniJNI.NLERichTextShadow_clone(this.swigCPtr, this);
        if (jNLERichTextShadow_clone == 0) {
            return null;
        }
        return new NLENode(jNLERichTextShadow_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLERichTextShadow(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLERichTextShadow(long j, boolean z) {
        super(NLEEditorJniJNI.NLERichTextShadow_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
