package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLERadiusCornerBorderFilter extends NLENode {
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

    public NLERadiusCornerBorderFilter() {
        this(NLEEditorJniJNI.new_NLERadiusCornerBorderFilter(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERadiusCornerBorderFilter_clone = NLEEditorJniJNI.NLERadiusCornerBorderFilter_clone(this.swigCPtr, this);
        if (jNLERadiusCornerBorderFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLERadiusCornerBorderFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERadiusCornerBorderFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLERadiusCornerBorderFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLERadiusCornerBorderFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
