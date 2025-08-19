package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes52.dex */
public class VideoPreviewConfig {
    public long LIZ;
    public boolean LIZIZ;

    public static native boolean getLoopNative(long j);

    public static native VideoPreviewConfig[] listFromJson(String str);

    public static native String listToJson(VideoPreviewConfig[] videoPreviewConfigArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setLoopNative(long j, boolean z);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public VideoPreviewConfig() {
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

    public VideoPreviewConfig(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
