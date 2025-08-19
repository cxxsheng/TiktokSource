package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLECaptionItem extends NLENode {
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

    public NLECaptionItem() {
        this(NLEEditorJniJNI.new_NLECaptionItem(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLECaptionItem_clone = NLEEditorJniJNI.NLECaptionItem_clone(this.swigCPtr, this);
        if (jNLECaptionItem_clone == 0) {
            return null;
        }
        return new NLENode(jNLECaptionItem_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLECaptionItem(j);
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

    public NLECaptionItem(long j, boolean z) {
        super(NLEEditorJniJNI.NLECaptionItem_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
