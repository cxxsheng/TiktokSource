package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class NLEImageRender {
    public transient long LIZ;
    public transient boolean LIZIZ = true;

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_NLEImageRender(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public NLEImageRender(long j) {
        this.LIZ = j;
    }
}
