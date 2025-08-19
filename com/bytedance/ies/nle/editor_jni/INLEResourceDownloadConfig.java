package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class INLEResourceDownloadConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_INLEResourceDownloadConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public INLEResourceDownloadConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
