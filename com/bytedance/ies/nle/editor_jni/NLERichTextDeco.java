package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLERichTextDeco extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERichTextDeco() {
        this(NLEEditorJniJNI.new_NLERichTextDeco(), true);
    }

    public final NLERichTextSolidRender LIZIZ() {
        long jNLERichTextDeco_getSolid = NLEEditorJniJNI.NLERichTextDeco_getSolid(this.swigCPtr, this);
        if (jNLERichTextDeco_getSolid == 0) {
            return null;
        }
        return new NLERichTextSolidRender(jNLERichTextDeco_getSolid, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLERichTextDeco_clone = NLEEditorJniJNI.NLERichTextDeco_clone(this.swigCPtr, this);
        if (jNLERichTextDeco_clone == 0) {
            return null;
        }
        return new NLENode(jNLERichTextDeco_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERichTextDeco(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLERichTextDeco nLERichTextDeco) {
        return nLERichTextDeco.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZJ(NLERichTextSolidRender nLERichTextSolidRender) {
        NLEEditorJniJNI.NLERichTextDeco_setSolid(this.swigCPtr, this, NLERichTextSolidRender.LIZ(nLERichTextSolidRender), nLERichTextSolidRender);
    }

    public NLERichTextDeco(long j, boolean z) {
        super(NLEEditorJniJNI.NLERichTextDeco_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
