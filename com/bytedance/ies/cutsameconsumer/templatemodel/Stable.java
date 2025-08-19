package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes52.dex */
public class Stable {
    public long LIZ;
    public boolean LIZIZ;

    public static native String getMatrixPathNative(long j);

    public static native long getStableLevelNative(long j);

    public static native Stable[] listFromJson(String str);

    public static native String listToJson(Stable[] stableArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setMatrixPathNative(long j, String str);

    public static native void setStableLevelNative(long j, long j2);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public Stable() {
        this.LIZ = nativeCreate();
    }

    public final void finalize() throws Throwable {
        if (!this.LIZIZ) {
            long j = this.LIZ;
            if (j != 0) {
                nativeRelease(j);
            }
        }
        this.LIZIZ = true;
        this.LIZ = 0L;
        super.finalize();
    }

    public Stable(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
