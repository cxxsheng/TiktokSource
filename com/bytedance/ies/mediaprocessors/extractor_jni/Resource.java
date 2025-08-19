package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class Resource {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public Resource() {
        this(MPFeatureExtractorJNI.new_Resource__SWIG_0());
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_Resource(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public Resource(long j) {
        this.LIZIZ = true;
        this.LIZ = j;
    }
}
