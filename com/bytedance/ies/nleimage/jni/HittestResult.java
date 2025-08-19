package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class HittestResult {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public HittestResult() {
        long jNew_HittestResult = NLEImageSwigJNI.new_HittestResult();
        this.LIZIZ = true;
        this.LIZ = jNew_HittestResult;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_HittestResult(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
