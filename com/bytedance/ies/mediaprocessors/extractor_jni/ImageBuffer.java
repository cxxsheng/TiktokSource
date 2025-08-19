package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class ImageBuffer {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public ImageBuffer() {
        long jNew_ImageBuffer__SWIG_0 = MPFeatureExtractorJNI.new_ImageBuffer__SWIG_0();
        this.LIZIZ = true;
        this.LIZ = jNew_ImageBuffer__SWIG_0;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_ImageBuffer(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
