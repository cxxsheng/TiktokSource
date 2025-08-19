package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class FilterHSLComponent {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public FilterHSLComponent() {
        this(NLEImageSwigJNI.new_FilterHSLComponent(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_FilterHSLComponent(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public FilterHSLComponent(long j, boolean z) {
        this.LIZIZ = z;
        this.LIZ = j;
    }
}
