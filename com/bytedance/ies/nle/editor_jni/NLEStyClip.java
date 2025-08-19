package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEStyClip extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEStyClip() {
        this(NLEEditorJniJNI.new_NLEStyClip(), true);
    }

    public final NLEPoint LIZIZ() {
        long jNLEStyClip_getLeftLower = NLEEditorJniJNI.NLEStyClip_getLeftLower(this.swigCPtr, this);
        if (jNLEStyClip_getLeftLower == 0) {
            return null;
        }
        return new NLEPoint(jNLEStyClip_getLeftLower, true);
    }

    public final NLEPoint LIZJ() {
        long jNLEStyClip_getLeftUpper = NLEEditorJniJNI.NLEStyClip_getLeftUpper(this.swigCPtr, this);
        if (jNLEStyClip_getLeftUpper == 0) {
            return null;
        }
        return new NLEPoint(jNLEStyClip_getLeftUpper, true);
    }

    public final NLEPoint LIZLLL() {
        long jNLEStyClip_getRightLower = NLEEditorJniJNI.NLEStyClip_getRightLower(this.swigCPtr, this);
        if (jNLEStyClip_getRightLower == 0) {
            return null;
        }
        return new NLEPoint(jNLEStyClip_getRightLower, true);
    }

    public final NLEPoint LJ() {
        long jNLEStyClip_getRightUpper = NLEEditorJniJNI.NLEStyClip_getRightUpper(this.swigCPtr, this);
        if (jNLEStyClip_getRightUpper == 0) {
            return null;
        }
        return new NLEPoint(jNLEStyClip_getRightUpper, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStyClip_clone = NLEEditorJniJNI.NLEStyClip_clone(this.swigCPtr, this);
        if (jNLEStyClip_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyClip_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyClip(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLEStyClip nLEStyClip) {
        if (nLEStyClip == null) {
            return 0L;
        }
        return nLEStyClip.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLEStyClip_setLeftLower(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public final void LJI(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLEStyClip_setLeftUpper(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public final void LJII(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLEStyClip_setRightLower(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public final void LJIIIIZZ(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLEStyClip_setRightUpper(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public NLEStyClip(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyClip_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
