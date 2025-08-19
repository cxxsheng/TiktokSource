package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETrackVirtual extends NLETrack {
    public transient boolean LIZJ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLETrackVirtual() {
        this(NLEEditorJniJNI.new_NLETrackVirtual(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETrackVirtual_clone = NLEEditorJniJNI.NLETrackVirtual_clone(this.swigCPtr, this);
        if (jNLETrackVirtual_clone == 0) {
            return null;
        }
        return new NLENode(jNLETrackVirtual_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZJ) {
                this.LIZJ = false;
                NLEEditorJniJNI.delete_NLETrackVirtual(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZJ = z;
        super.swigSetCMemOwn(z);
    }

    public NLETrackVirtual(long j, boolean z) {
        super(NLEEditorJniJNI.NLETrackVirtual_SWIGSmartPtrUpcast(j), true);
        this.LIZJ = z;
        this.swigCPtr = j;
    }
}
