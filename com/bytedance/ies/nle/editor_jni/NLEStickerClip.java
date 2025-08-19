package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEStickerClip extends NLEStyBasicAttributes {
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

    public NLEStickerClip() {
        this(NLEEditorJniJNI.new_NLEStickerClip(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStickerClip_clone = NLEEditorJniJNI.NLEStickerClip_clone(this.swigCPtr, this);
        if (jNLEStickerClip_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStickerClip_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEStyBasicAttributes, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEStickerClip(j);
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

    public NLEStickerClip(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStickerClip_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
