package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum VideoSourceType {
    MEDIA(1),
    CAMERA(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static VideoSourceType swigToEnum(int i) {
        VideoSourceType[] videoSourceTypeArr = (VideoSourceType[]) VideoSourceType.class.getEnumConstants();
        if (i < videoSourceTypeArr.length && i >= 0) {
            VideoSourceType videoSourceType = videoSourceTypeArr[i];
            if (videoSourceType.swigValue == i) {
                return videoSourceType;
            }
        }
        for (VideoSourceType videoSourceType2 : videoSourceTypeArr) {
            if (videoSourceType2.swigValue == i) {
                return videoSourceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(VideoSourceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    VideoSourceType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    VideoSourceType(VideoSourceType videoSourceType) {
        int i = videoSourceType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    VideoSourceType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
