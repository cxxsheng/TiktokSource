package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class Config {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public Config() {
        this(MPFeatureExtractorJNI.new_Config());
    }

    public final Object clone() {
        long jConfig_clone = MPFeatureExtractorJNI.Config_clone(this.LIZ, this);
        if (jConfig_clone == 0) {
            return null;
        }
        return new Config(jConfig_clone);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MPFeatureExtractorJNI.delete_Config(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public Config(long j) {
        this.LIZIZ = true;
        this.LIZ = j;
    }
}
