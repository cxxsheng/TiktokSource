package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum NLE_COMPILE_TYPE {
    COMPILE_TYPE_MP4,
    COMPILE_TYPE_GIF,
    COMPILE_TYPE_HIGH_GIF,
    COMPILE_TYPE_JPEG,
    COMPILE_TYPE_PNG,
    COMPILE_TYPE_AAC,
    COMPILE_TYPE_WAV,
    COMPILE_TYPE_WEBP,
    COMPILE_TYPE_HEIF;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLE_COMPILE_TYPE swigToEnum(int i) {
        NLE_COMPILE_TYPE[] nle_compile_typeArr = (NLE_COMPILE_TYPE[]) NLE_COMPILE_TYPE.class.getEnumConstants();
        if (i < nle_compile_typeArr.length && i >= 0) {
            NLE_COMPILE_TYPE nle_compile_type = nle_compile_typeArr[i];
            if (nle_compile_type.swigValue == i) {
                return nle_compile_type;
            }
        }
        for (NLE_COMPILE_TYPE nle_compile_type2 : nle_compile_typeArr) {
            if (nle_compile_type2.swigValue == i) {
                return nle_compile_type2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLE_COMPILE_TYPE.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLE_COMPILE_TYPE() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLE_COMPILE_TYPE(NLE_COMPILE_TYPE nle_compile_type) {
        int i = nle_compile_type.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLE_COMPILE_TYPE(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
