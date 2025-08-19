package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class EffectCamShadowData {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public EffectCamShadowData() {
        this(NLEEditorJniJNI.new_EffectCamShadowData(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_EffectCamShadowData(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public EffectCamShadowData(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
