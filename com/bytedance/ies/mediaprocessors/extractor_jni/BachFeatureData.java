package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class BachFeatureData {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public BachFeatureData() {
        long jNew_BachFeatureData = MPFeatureExtractorJNI.new_BachFeatureData();
        this.LIZIZ = true;
        this.LIZ = jNew_BachFeatureData;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_BachFeatureData(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
