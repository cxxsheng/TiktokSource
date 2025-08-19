package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESegment extends NLENode {
    public transient boolean swigCMemOwnDerived;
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

    public long getDuration() {
        return NLEEditorJniJNI.NLESegment_getDuration(this.swigCPtr, this);
    }

    public NLEResType getType() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLESegment_getType(this.swigCPtr, this));
    }

    public NLESegment() {
        this(NLEEditorJniJNI.new_NLESegment(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegment_clone = NLEEditorJniJNI.NLESegment_clone(this.swigCPtr, this);
        if (jNLESegment_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegment_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEEditorJniJNI.delete_NLESegment(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public NLEResourceNode getResource() {
        long jNLESegment_getResource = NLEEditorJniJNI.NLESegment_getResource(this.swigCPtr, this);
        if (jNLESegment_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegment_getResource, true);
    }

    public static long getCPtr(NLESegment nLESegment) {
        if (nLESegment == null) {
            return 0L;
        }
        return nLESegment.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public static NLESegment dynamicCast(NLENode nLENode) {
        long jNLESegment_dynamicCast = NLEEditorJniJNI.NLESegment_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegment_dynamicCast == 0) {
            return null;
        }
        return new NLESegment(jNLESegment_dynamicCast, true);
    }

    public NLESegment(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegment_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
