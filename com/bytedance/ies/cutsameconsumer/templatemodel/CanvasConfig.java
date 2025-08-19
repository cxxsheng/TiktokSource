package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes19.dex */
public class CanvasConfig {
    public long LIZ;
    public boolean LIZIZ;

    public static native long getHeightNative(long j);

    public static native String getRatioNative(long j);

    public static native long getWidthNative(long j);

    public static native CanvasConfig[] listFromJson(String str);

    public static native String listToJson(CanvasConfig[] canvasConfigArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setHeightNative(long j, long j2);

    public static native void setRatioNative(long j, String str);

    public static native void setWidthNative(long j, long j2);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public CanvasConfig() {
        this.LIZ = nativeCreate();
    }

    public final String LIZIZ() {
        LIZ();
        return getRatioNative(this.LIZ);
    }

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZ != 0) {
        } else {
            throw new IllegalStateException("CanvasConfig is dead object");
        }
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

    public CanvasConfig(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
