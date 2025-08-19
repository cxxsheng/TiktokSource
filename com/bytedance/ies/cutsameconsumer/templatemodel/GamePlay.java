package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes52.dex */
public class GamePlay {
    public long LIZ;
    public boolean LIZIZ;

    public static native String getAlgorithmNative(long j);

    public static native String getPathNative(long j);

    public static native boolean getReshapeNative(long j);

    public static native GamePlay[] listFromJson(String str);

    public static native String listToJson(GamePlay[] gamePlayArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setAlgorithmNative(long j, String str);

    public static native void setPathNative(long j, String str);

    public static native void setReshapeNative(long j, boolean z);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public GamePlay() {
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

    public GamePlay(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
