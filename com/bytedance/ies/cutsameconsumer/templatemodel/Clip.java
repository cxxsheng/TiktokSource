package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes19.dex */
public class Clip {
    public long LIZ;
    public boolean LIZIZ;

    public static native double getAlphaNative(long j);

    public static native Flip getFlipNative(long j);

    public static native double getRotationNative(long j);

    public static native Point getScaleNative(long j);

    public static native Point getTransformNative(long j);

    public static native Clip[] listFromJson(String str);

    public static native String listToJson(Clip[] clipArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setAlphaNative(long j, double d);

    public static native void setFlipNative(long j, Flip flip);

    public static native void setRotationNative(long j, double d);

    public static native void setScaleNative(long j, Point point);

    public static native void setTransformNative(long j, Point point);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public Clip() {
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

    public Clip(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
