package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class TemplateInfo extends NLENode {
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

    public TemplateInfo() {
        this(NLETemplateJNI.new_TemplateInfo(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jTemplateInfo_clone = NLETemplateJNI.TemplateInfo_clone(this.swigCPtr, this);
        if (jTemplateInfo_clone == 0) {
            return null;
        }
        return new NLENode(jTemplateInfo_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLETemplateJNI.delete_TemplateInfo(j);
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

    public TemplateInfo(long j, boolean z) {
        super(NLETemplateJNI.TemplateInfo_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
