package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum AEPixelFormat {
    INVALID(-1),
    RGBA8UNORM(0),
    BGRA8UNORM(1),
    BGR8UNORM(2),
    RGB8UNORM(3),
    GRAY8(4),
    YUV420P(5),
    NV12(6),
    NV21(7),
    RG8UNORM(8),
    RGBA16SFLOAT(9),
    RGBA32SFLOAT(10),
    R32Sfloat(11),
    R32Sint(12),
    R16Sfloat(13),
    R16Sint(14);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static AEPixelFormat swigToEnum(int i) {
        AEPixelFormat[] aEPixelFormatArr = (AEPixelFormat[]) AEPixelFormat.class.getEnumConstants();
        if (i < aEPixelFormatArr.length && i >= 0) {
            AEPixelFormat aEPixelFormat = aEPixelFormatArr[i];
            if (aEPixelFormat.swigValue == i) {
                return aEPixelFormat;
            }
        }
        for (AEPixelFormat aEPixelFormat2 : aEPixelFormatArr) {
            if (aEPixelFormat2.swigValue == i) {
                return aEPixelFormat2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(AEPixelFormat.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    AEPixelFormat() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    AEPixelFormat(AEPixelFormat aEPixelFormat) {
        int i = aEPixelFormat.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    AEPixelFormat(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
