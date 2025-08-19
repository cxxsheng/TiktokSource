package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEAIMappingInfo extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEAIMappingInfo() {
        this(NLETemplateJNI.new_NLEAIMappingInfo(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEAIMappingInfo_clone = NLETemplateJNI.NLEAIMappingInfo_clone(this.swigCPtr, this);
        if (jNLEAIMappingInfo_clone == 0) {
            return null;
        }
        return new NLENode(jNLEAIMappingInfo_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLETemplateJNI.delete_NLEAIMappingInfo(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void checkFeatureList(String str) {
        NLETemplateJNI.NLEAIMappingInfo_checkFeatureList(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLEAIMappingInfo(long j, boolean z) {
        super(NLETemplateJNI.NLEAIMappingInfo_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
