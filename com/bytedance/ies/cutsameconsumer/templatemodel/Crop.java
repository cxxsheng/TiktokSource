package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes19.dex */
public class Crop {
    public long LIZ;
    public boolean LIZIZ;

    public static native double getLowerLeftXNative(long j);

    public static native double getLowerLeftYNative(long j);

    public static native double getLowerRightXNative(long j);

    public static native double getLowerRightYNative(long j);

    public static native double getUpperLeftXNative(long j);

    public static native double getUpperLeftYNative(long j);

    public static native double getUpperRightXNative(long j);

    public static native double getUpperRightYNative(long j);

    public static native Crop[] listFromJson(String str);

    public static native String listToJson(Crop[] cropArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setLowerLeftXNative(long j, double d);

    public static native void setLowerLeftYNative(long j, double d);

    public static native void setLowerRightXNative(long j, double d);

    public static native void setLowerRightYNative(long j, double d);

    public static native void setUpperLeftXNative(long j, double d);

    public static native void setUpperLeftYNative(long j, double d);

    public static native void setUpperRightXNative(long j, double d);

    public static native void setUpperRightYNative(long j, double d);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public Crop() {
        this.LIZ = nativeCreate();
    }

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZ != 0) {
        } else {
            throw new IllegalStateException("Crop is dead object");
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

    public Crop(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
