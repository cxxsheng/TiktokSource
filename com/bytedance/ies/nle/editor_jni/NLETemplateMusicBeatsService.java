package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETemplateMusicBeatsService {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLETemplateMusicBeatsService() {
        this(NLETemplateJNI.new_NLETemplateMusicBeatsService(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLETemplateMusicBeatsService(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLETemplateMusicBeatsService(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
