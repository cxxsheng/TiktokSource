package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETextClip extends NLEStyBasicAttributes {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLETextClip() {
        this(NLEEditorJniJNI.new_NLETextClip(), true);
    }

    public final NLEStyNewText LIZLLL() {
        long jNLETextClip_getContentStyle = NLEEditorJniJNI.NLETextClip_getContentStyle(this.swigCPtr, this);
        if (jNLETextClip_getContentStyle == 0) {
            return null;
        }
        return new NLEStyNewText(jNLETextClip_getContentStyle, true);
    }

    public final NLERichText LJ() {
        long jNLETextClip_getRichText = NLEEditorJniJNI.NLETextClip_getRichText(this.swigCPtr, this);
        if (jNLETextClip_getRichText == 0) {
            return null;
        }
        return new NLERichText(jNLETextClip_getRichText, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETextClip_clone = NLEEditorJniJNI.NLETextClip_clone(this.swigCPtr, this);
        if (jNLETextClip_clone == 0) {
            return null;
        }
        return new NLENode(jNLETextClip_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLETextClip(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(NLEStyNewText nLEStyNewText) {
        NLEEditorJniJNI.NLETextClip_setContentStyle(this.swigCPtr, this, NLEStyNewText.LIZ(nLEStyNewText), nLEStyNewText);
    }

    public NLETextClip(long j, boolean z) {
        super(NLEEditorJniJNI.NLETextClip_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
