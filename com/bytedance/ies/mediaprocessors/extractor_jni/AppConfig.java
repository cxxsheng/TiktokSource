package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class AppConfig {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public AppConfig() {
        long jNew_AppConfig = MPFeatureExtractorJNI.new_AppConfig();
        this.LIZIZ = true;
        this.LIZ = jNew_AppConfig;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_AppConfig(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
