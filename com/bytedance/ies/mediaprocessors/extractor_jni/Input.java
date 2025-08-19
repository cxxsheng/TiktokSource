package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class Input {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public Input() {
        this(MPFeatureExtractorJNI.new_Input__SWIG_0());
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_Input(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public Input(long j) {
        this.LIZIZ = true;
        this.LIZ = j;
    }
}
