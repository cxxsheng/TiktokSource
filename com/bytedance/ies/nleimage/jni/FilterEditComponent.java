package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class FilterEditComponent {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public FilterEditComponent() {
        this(NLEImageSwigJNI.new_FilterEditComponent(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_FilterEditComponent(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public FilterEditComponent(long j, boolean z) {
        this.LIZIZ = z;
        this.LIZ = j;
    }
}
