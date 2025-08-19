package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLENodeGroup extends NLENode {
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

    public NLENodeGroup() {
        this(NLEEditorJniJNI.new_NLENodeGroup(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLENodeGroup_clone = NLEEditorJniJNI.NLENodeGroup_clone(this.swigCPtr, this);
        if (jNLENodeGroup_clone == 0) {
            return null;
        }
        return new NLENode(jNLENodeGroup_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLENodeGroup(j);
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

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final boolean addToWorking(NLENode nLENode) {
        return NLEEditorJniJNI.NLENodeGroup_addToWorking(this.swigCPtr, this, NLENode.getCPtr(nLENode), nLENode);
    }

    public NLENodeGroup(long j, boolean z) {
        super(NLEEditorJniJNI.NLENodeGroup_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
