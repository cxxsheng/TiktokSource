package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETrackImageTemplateEffect extends NLETrack {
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

    public NLETrackImageTemplateEffect() {
        this(NLEEditorJniJNI.new_NLETrackImageTemplateEffect(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETrackImageTemplateEffect_clone = NLEEditorJniJNI.NLETrackImageTemplateEffect_clone(this.swigCPtr, this);
        if (jNLETrackImageTemplateEffect_clone == 0) {
            return null;
        }
        return new NLENode(jNLETrackImageTemplateEffect_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZJ) {
                this.LIZJ = false;
                NLEEditorJniJNI.delete_NLETrackImageTemplateEffect(j);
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

    public NLETrackImageTemplateEffect(long j, boolean z) {
        super(NLEEditorJniJNI.NLETrackImageTemplateEffect_SWIGSmartPtrUpcast(j), true);
        this.LIZJ = z;
        this.swigCPtr = j;
    }
}
