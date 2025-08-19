package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes50.dex */
public class MaskConfig {
    public long LIZ;
    public boolean LIZIZ;

    public static native double getAspectRatioNative(long j);

    public static native double getCenterXNative(long j);

    public static native double getCenterYNative(long j);

    public static native double getFeatherNative(long j);

    public static native double getHeightNative(long j);

    public static native boolean getInvertNative(long j);

    public static native double getRotationNative(long j);

    public static native double getRoundCornerNative(long j);

    public static native double getWidthNative(long j);

    public static native MaskConfig[] listFromJson(String str);

    public static native String listToJson(MaskConfig[] maskConfigArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setAspectRatioNative(long j, double d);

    public static native void setCenterXNative(long j, double d);

    public static native void setCenterYNative(long j, double d);

    public static native void setFeatherNative(long j, double d);

    public static native void setHeightNative(long j, double d);

    public static native void setInvertNative(long j, boolean z);

    public static native void setRotationNative(long j, double d);

    public static native void setRoundCornerNative(long j, double d);

    public static native void setWidthNative(long j, double d);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public MaskConfig() {
        this.LIZ = nativeCreate();
    }

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZ != 0) {
        } else {
            throw new IllegalStateException("MaskConfig is dead object");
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

    public MaskConfig(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
