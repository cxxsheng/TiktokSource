package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class ErrorPair {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public ErrorPair() {
        long jNew_ErrorPair__SWIG_0 = MPFeatureExtractorJNI.new_ErrorPair__SWIG_0();
        this.LIZIZ = true;
        this.LIZ = jNew_ErrorPair__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_ErrorPair(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
