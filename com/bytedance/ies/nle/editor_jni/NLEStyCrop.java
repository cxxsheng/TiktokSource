package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEStyCrop extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final float LIZIZ() {
        return NLEEditorJniJNI.NLEStyCrop_getXLeftLower(this.swigCPtr, this);
    }

    public final float LIZJ() {
        return NLEEditorJniJNI.NLEStyCrop_getXLeftUpper(this.swigCPtr, this);
    }

    public final float LIZLLL() {
        return NLEEditorJniJNI.NLEStyCrop_getXRightLower(this.swigCPtr, this);
    }

    public final float LJ() {
        return NLEEditorJniJNI.NLEStyCrop_getXRightUpper(this.swigCPtr, this);
    }

    public final float LJFF() {
        return NLEEditorJniJNI.NLEStyCrop_getYLeftLower(this.swigCPtr, this);
    }

    public final float LJI() {
        return NLEEditorJniJNI.NLEStyCrop_getYLeftUpper(this.swigCPtr, this);
    }

    public final float LJII() {
        return NLEEditorJniJNI.NLEStyCrop_getYRightLower(this.swigCPtr, this);
    }

    public final float LJIIIIZZ() {
        return NLEEditorJniJNI.NLEStyCrop_getYRightUpper(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEStyCrop() {
        this(NLEEditorJniJNI.new_NLEStyCrop(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStyCrop_clone = NLEEditorJniJNI.NLEStyCrop_clone(this.swigCPtr, this);
        if (jNLEStyCrop_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyCrop_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyCrop(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLEStyCrop nLEStyCrop) {
        if (nLEStyCrop == null) {
            return 0L;
        }
        return nLEStyCrop.swigCPtr;
    }

    public final void LJIIIZ(float f) {
        NLEEditorJniJNI.NLEStyCrop_setXLeftLower(this.swigCPtr, this, f);
    }

    public final void LJIIJ(float f) {
        NLEEditorJniJNI.NLEStyCrop_setXLeftUpper(this.swigCPtr, this, f);
    }

    public final void LJIIJJI(float f) {
        NLEEditorJniJNI.NLEStyCrop_setXRightLower(this.swigCPtr, this, f);
    }

    public final void LJIIL(float f) {
        NLEEditorJniJNI.NLEStyCrop_setXRightUpper(this.swigCPtr, this, f);
    }

    public final void LJIILIIL(float f) {
        NLEEditorJniJNI.NLEStyCrop_setYLeftLower(this.swigCPtr, this, f);
    }

    public final void LJIILJJIL(float f) {
        NLEEditorJniJNI.NLEStyCrop_setYLeftUpper(this.swigCPtr, this, f);
    }

    public final void LJIILL(float f) {
        NLEEditorJniJNI.NLEStyCrop_setYRightLower(this.swigCPtr, this, f);
    }

    public final void LJIILLIIL(float f) {
        NLEEditorJniJNI.NLEStyCrop_setYRightUpper(this.swigCPtr, this, f);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLEStyCrop(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyCrop_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
