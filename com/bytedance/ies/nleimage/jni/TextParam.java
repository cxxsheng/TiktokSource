package com.bytedance.ies.nleimage.jni;

/* loaded from: classes24.dex */
public final class TextParam {
    public transient long LIZ;
    public transient boolean LIZIZ = true;

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_TextParam(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public TextParam(long j) {
        this.LIZ = j;
    }
}
