package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public final class VoidIntFunc {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public VoidIntFunc() {
        long jNew_VoidIntFunc = MediaDelegatesJNI.new_VoidIntFunc();
        this.LIZIZ = true;
        this.LIZ = jNew_VoidIntFunc;
        MediaDelegatesJNI.VoidIntFunc_director_connect(this, jNew_VoidIntFunc, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    MediaDelegatesJNI.delete_VoidIntFunc(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
