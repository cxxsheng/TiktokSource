package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum NLE_ENCODE_BITRATE_MODE {
    ENCODE_BITRATE_ABR,
    ENCODE_BITRATE_CRF,
    ENCODE_BITRATE_QP,
    ENCODE_BITRATE_VBR;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLE_ENCODE_BITRATE_MODE swigToEnum(int i) {
        NLE_ENCODE_BITRATE_MODE[] nle_encode_bitrate_modeArr = (NLE_ENCODE_BITRATE_MODE[]) NLE_ENCODE_BITRATE_MODE.class.getEnumConstants();
        if (i < nle_encode_bitrate_modeArr.length && i >= 0) {
            NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode = nle_encode_bitrate_modeArr[i];
            if (nle_encode_bitrate_mode.swigValue == i) {
                return nle_encode_bitrate_mode;
            }
        }
        for (NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode2 : nle_encode_bitrate_modeArr) {
            if (nle_encode_bitrate_mode2.swigValue == i) {
                return nle_encode_bitrate_mode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLE_ENCODE_BITRATE_MODE.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLE_ENCODE_BITRATE_MODE() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLE_ENCODE_BITRATE_MODE(NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode) {
        int i = nle_encode_bitrate_mode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLE_ENCODE_BITRATE_MODE(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
