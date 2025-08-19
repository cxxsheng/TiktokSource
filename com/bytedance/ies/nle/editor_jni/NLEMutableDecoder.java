package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMutableDecoder {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMutableDecoder() {
        this(NLETemplateJNI.new_NLEMutableDecoder(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLEMutableDecoder(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMutableDecoder(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
