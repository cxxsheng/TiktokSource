package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes50.dex */
public class Point {
    public long LIZ;
    public boolean LIZIZ;

    public static native double getXNative(long j);

    public static native double getYNative(long j);

    public static native Point[] listFromJson(String str);

    public static native String listToJson(Point[] pointArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setXNative(long j, double d);

    public static native void setYNative(long j, double d);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public Point() {
        this.LIZ = nativeCreate();
    }

    public final double LIZIZ() {
        LIZ();
        return getXNative(this.LIZ);
    }

    public final double LIZJ() {
        LIZ();
        return getYNative(this.LIZ);
    }

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZ != 0) {
        } else {
            throw new IllegalStateException("Point is dead object");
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

    public final void LIZLLL(double d) {
        LIZ();
        setXNative(this.LIZ, d);
    }

    public final void LJ(double d) {
        LIZ();
        setYNative(this.LIZ, d);
    }

    public Point(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
