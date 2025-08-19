package com.bytedance.ieslivestreamsdk.tools;

/* loaded from: classes8.dex */
public class NativeObject {
    public long mNativeObj;

    private native void nativeRelease(long j);

    private long getNativeObj() {
        return this.mNativeObj;
    }

    public void finalize() {
        if (this.mNativeObj != 0) {
            release();
        }
    }

    public String getDerivedClassName() {
        return getClass().getSimpleName();
    }

    public synchronized void release() {
        long j = this.mNativeObj;
        if (j != 0) {
            nativeRelease(j);
            this.mNativeObj = 0L;
        }
    }

    public void setNativeObj(long j) {
        this.mNativeObj = j;
    }
}
