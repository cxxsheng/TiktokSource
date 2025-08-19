package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public final class RequestMultiFormPart {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public RequestMultiFormPart() {
        this(MediaDelegatesJNI.new_RequestMultiFormPart());
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MediaDelegatesJNI.delete_RequestMultiFormPart(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public RequestMultiFormPart(long j) {
        this.LIZIZ = true;
        this.LIZ = j;
    }
}
