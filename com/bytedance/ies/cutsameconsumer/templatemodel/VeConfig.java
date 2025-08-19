package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes52.dex */
public class VeConfig {
    public long LIZ;
    public boolean LIZIZ;

    public static native boolean getAutoPrepareNative(long j);

    public static native boolean getVeCtrlSurfaceNative(long j);

    public static native VeConfig[] listFromJson(String str);

    public static native String listToJson(VeConfig[] veConfigArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setAutoPrepareNative(long j, boolean z);

    public static native void setVeCtrlSurfaceNative(long j, boolean z);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public VeConfig() {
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

    public VeConfig(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
