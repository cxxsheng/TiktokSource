package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESegmentComposite extends NLESegment {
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

    public NLESegmentComposite() {
        this(NLEEditorJniJNI.new_NLESegmentComposite(), true);
    }

    public final NLEResourceComposite LIZ() {
        long jNLESegmentComposite_getCompositeResource = NLEEditorJniJNI.NLESegmentComposite_getCompositeResource(this.swigCPtr, this);
        if (jNLESegmentComposite_getCompositeResource == 0) {
            return null;
        }
        return new NLEResourceComposite(jNLESegmentComposite_getCompositeResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentComposite_clone = NLEEditorJniJNI.NLESegmentComposite_clone(this.swigCPtr, this);
        if (jNLESegmentComposite_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentComposite_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentComposite(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZIZ(NLEResourceComposite nLEResourceComposite) {
        NLEEditorJniJNI.NLESegmentComposite_setCompositeResource(this.swigCPtr, this, NLEResourceComposite.LJIJJ(nLEResourceComposite), nLEResourceComposite);
    }

    public NLESegmentComposite(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentComposite_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
