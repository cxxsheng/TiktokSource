package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class Size {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public Size() {
        long jNew_Size = NLEImageSwigJNI.new_Size();
        this.LIZIZ = true;
        this.LIZ = jNew_Size;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_Size(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
