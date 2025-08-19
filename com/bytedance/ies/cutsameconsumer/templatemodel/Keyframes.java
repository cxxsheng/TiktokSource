package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes50.dex */
public class Keyframes {
    public long LIZ;
    public boolean LIZIZ;

    public static native AdjustKeyframe[] getAdjustsNative(long j);

    public static native AudioKeyframe[] getAudiosNative(long j);

    public static native FilterKeyframe[] getFiltersNative(long j);

    public static native StickerKeyframe[] getStickersNative(long j);

    public static native TextKeyframe[] getTextsNative(long j);

    public static native VideoKeyframe[] getVideosNative(long j);

    public static native Keyframes[] listFromJson(String str);

    public static native String listToJson(Keyframes[] keyframesArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setAdjustsNative(long j, AdjustKeyframe[] adjustKeyframeArr);

    public static native void setAudiosNative(long j, AudioKeyframe[] audioKeyframeArr);

    public static native void setFiltersNative(long j, FilterKeyframe[] filterKeyframeArr);

    public static native void setStickersNative(long j, StickerKeyframe[] stickerKeyframeArr);

    public static native void setTextsNative(long j, TextKeyframe[] textKeyframeArr);

    public static native void setVideosNative(long j, VideoKeyframe[] videoKeyframeArr);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public Keyframes() {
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

    public Keyframes(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
