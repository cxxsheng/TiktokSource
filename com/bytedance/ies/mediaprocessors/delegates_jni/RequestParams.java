package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public final class RequestParams {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public RequestParams() {
        this(MediaDelegatesJNI.new_RequestParams());
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MediaDelegatesJNI.delete_RequestParams(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public RequestParams(long j) {
        this.LIZIZ = true;
        this.LIZ = j;
    }
}
