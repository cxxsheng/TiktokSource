package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes19.dex */
public class VideoSegment {
    public long LIZ;
    public boolean LIZIZ;

    public static native long getAiMattingNative(long j);

    public static native String getAlignModeNative(long j);

    public static native String getBlendPathNative(long j);

    public static native long getCartoonTypeNative(long j);

    public static native Clip getClipNative(long j);

    public static native Crop getCropNative(long j);

    public static native double getCropScaleNative(long j);

    public static native long getDurationNative(long j);

    public static native String[] getFramesNative(long j);

    public static native String getGameplayAlgorithmNative(long j);

    public static native long getHeightNative(long j);

    public static native String getIdNative(long j);

    public static native boolean getIsCartoonNative(long j);

    public static native boolean getIsMutableNative(long j);

    public static native boolean getIsReverseNative(long j);

    public static native boolean getIsSubVideoNative(long j);

    public static native String getMaterialIdNative(long j);

    public static native String getOriginPathNative(long j);

    public static native String getPathNative(long j);

    public static native String getRelationVideoGroupNative(long j);

    public static native long getSourceStartTimeNative(long j);

    public static native long getTargetStartTimeNative(long j);

    public static native String getTypeNative(long j);

    public static native double getVolumeNative(long j);

    public static native long getWidthNative(long j);

    public static native VideoSegment[] listFromJson(String str);

    public static native String listToJson(VideoSegment[] videoSegmentArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setAiMattingNative(long j, long j2);

    public static native void setAlignModeNative(long j, String str);

    public static native void setBlendPathNative(long j, String str);

    public static native void setCartoonTypeNative(long j, long j2);

    public static native void setClipNative(long j, Clip clip);

    public static native void setCropNative(long j, Crop crop);

    public static native void setCropScaleNative(long j, double d);

    public static native void setDurationNative(long j, long j2);

    public static native void setFramesNative(long j, String[] strArr);

    public static native void setGameplayAlgorithmNative(long j, String str);

    public static native void setHeightNative(long j, long j2);

    public static native void setIdNative(long j, String str);

    public static native void setIsCartoonNative(long j, boolean z);

    public static native void setIsMutableNative(long j, boolean z);

    public static native void setIsReverseNative(long j, boolean z);

    public static native void setIsSubVideoNative(long j, boolean z);

    public static native void setMaterialIdNative(long j, String str);

    public static native void setOriginPathNative(long j, String str);

    public static native void setPathNative(long j, String str);

    public static native void setRelationVideoGroupNative(long j, String str);

    public static native void setSourceStartTimeNative(long j, long j2);

    public static native void setTargetStartTimeNative(long j, long j2);

    public static native void setTypeNative(long j, String str);

    public static native void setVolumeNative(long j, double d);

    public static native void setWidthNative(long j, long j2);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public VideoSegment() {
        this.LIZ = nativeCreate();
    }

    public final Crop LIZIZ() {
        LIZ();
        return getCropNative(this.LIZ);
    }

    public final String LIZJ() {
        LIZ();
        return getPathNative(this.LIZ);
    }

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZ != 0) {
        } else {
            throw new IllegalStateException("VideoSegment is dead object");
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

    public VideoSegment(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
