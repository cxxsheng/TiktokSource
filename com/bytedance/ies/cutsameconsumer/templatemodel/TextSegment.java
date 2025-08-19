package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes19.dex */
public class TextSegment {
    public long LIZ;
    public boolean LIZIZ;

    public static native long getDurationNative(long j);

    public static native boolean getIsMutableNative(long j);

    public static native String getMaterialIdNative(long j);

    public static native double getRotationNative(long j);

    public static native long getTargetStartTimeNative(long j);

    public static native String getTextNative(long j);

    public static native TextSegment[] listFromJson(String str);

    public static native String listToJson(TextSegment[] textSegmentArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setDurationNative(long j, long j2);

    public static native void setIsMutableNative(long j, boolean z);

    public static native void setMaterialIdNative(long j, String str);

    public static native void setRotationNative(long j, double d);

    public static native void setTargetStartTimeNative(long j, long j2);

    public static native void setTextNative(long j, String str);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public TextSegment() {
        this.LIZ = nativeCreate();
    }

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZ != 0) {
        } else {
            throw new IllegalStateException("TextSegment is dead object");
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

    public TextSegment(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
