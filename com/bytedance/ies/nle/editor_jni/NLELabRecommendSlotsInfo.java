package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLELabRecommendSlotsInfo {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLELabRecommendSlotsInfo() {
        this(NLETemplateJNI.new_NLELabRecommendSlotsInfo(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLELabRecommendSlotsInfo(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLELabRecommendSlotsInfo(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
