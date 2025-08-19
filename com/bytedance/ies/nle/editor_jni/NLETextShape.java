package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETextShape extends NLEStyBasicAttributes {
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

    public NLETextShape() {
        this(NLEEditorJniJNI.new_NLETextShape(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETextShape_clone = NLEEditorJniJNI.NLETextShape_clone(this.swigCPtr, this);
        if (jNLETextShape_clone == 0) {
            return null;
        }
        return new NLENode(jNLETextShape_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLETextShape(j);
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

    public NLETextShape(long j, boolean z) {
        super(NLEEditorJniJNI.NLETextShape_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
