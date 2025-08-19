package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLERenderProxySegment extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERenderProxySegment() {
        this(NLEEditorJniJNI.new_NLERenderProxySegment(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERenderProxySegment_clone = NLEEditorJniJNI.NLERenderProxySegment_clone(this.swigCPtr, this);
        if (jNLERenderProxySegment_clone == 0) {
            return null;
        }
        return new NLENode(jNLERenderProxySegment_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERenderProxySegment(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLERenderProxySegment_getResource = NLEEditorJniJNI.NLERenderProxySegment_getResource(this.swigCPtr, this);
        if (jNLERenderProxySegment_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLERenderProxySegment_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLERenderProxySegment(long j, boolean z) {
        super(NLEEditorJniJNI.NLERenderProxySegment_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
