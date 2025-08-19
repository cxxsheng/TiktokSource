package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEGetCompileVideoFramesType {
    GET_COMPILE_FIRST_FRAME_TYPE_VEBITMAP,
    GET_COMPILE_FIRST_FRAME_TYPE_BITMAP,
    GET_COMPILE_FIRST_FRAME_TYPE_DATA;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEGetCompileVideoFramesType swigToEnum(int i) {
        NLEGetCompileVideoFramesType[] nLEGetCompileVideoFramesTypeArr = (NLEGetCompileVideoFramesType[]) NLEGetCompileVideoFramesType.class.getEnumConstants();
        if (i < nLEGetCompileVideoFramesTypeArr.length && i >= 0) {
            NLEGetCompileVideoFramesType nLEGetCompileVideoFramesType = nLEGetCompileVideoFramesTypeArr[i];
            if (nLEGetCompileVideoFramesType.swigValue == i) {
                return nLEGetCompileVideoFramesType;
            }
        }
        for (NLEGetCompileVideoFramesType nLEGetCompileVideoFramesType2 : nLEGetCompileVideoFramesTypeArr) {
            if (nLEGetCompileVideoFramesType2.swigValue == i) {
                return nLEGetCompileVideoFramesType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEGetCompileVideoFramesType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEGetCompileVideoFramesType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEGetCompileVideoFramesType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEGetCompileVideoFramesType(NLEGetCompileVideoFramesType nLEGetCompileVideoFramesType) {
        int i = nLEGetCompileVideoFramesType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
