package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLERichTextRenderType {
    NONE(-1),
    SOLID(0),
    GRADIENT(1),
    TEXTURE(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLERichTextRenderType swigToEnum(int i) {
        NLERichTextRenderType[] nLERichTextRenderTypeArr = (NLERichTextRenderType[]) NLERichTextRenderType.class.getEnumConstants();
        if (i < nLERichTextRenderTypeArr.length && i >= 0) {
            NLERichTextRenderType nLERichTextRenderType = nLERichTextRenderTypeArr[i];
            if (nLERichTextRenderType.swigValue == i) {
                return nLERichTextRenderType;
            }
        }
        for (NLERichTextRenderType nLERichTextRenderType2 : nLERichTextRenderTypeArr) {
            if (nLERichTextRenderType2.swigValue == i) {
                return nLERichTextRenderType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLERichTextRenderType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLERichTextRenderType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLERichTextRenderType(NLERichTextRenderType nLERichTextRenderType) {
        int i = nLERichTextRenderType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLERichTextRenderType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
