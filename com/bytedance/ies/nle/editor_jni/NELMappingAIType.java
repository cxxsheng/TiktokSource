package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NELMappingAIType {
    Default(0),
    Image2image(1),
    Image2video(2),
    Image2text(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NELMappingAIType swigToEnum(int i) {
        NELMappingAIType[] nELMappingAITypeArr = (NELMappingAIType[]) NELMappingAIType.class.getEnumConstants();
        if (i < nELMappingAITypeArr.length && i >= 0) {
            NELMappingAIType nELMappingAIType = nELMappingAITypeArr[i];
            if (nELMappingAIType.swigValue == i) {
                return nELMappingAIType;
            }
        }
        for (NELMappingAIType nELMappingAIType2 : nELMappingAITypeArr) {
            if (nELMappingAIType2.swigValue == i) {
                return nELMappingAIType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NELMappingAIType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NELMappingAIType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NELMappingAIType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NELMappingAIType(NELMappingAIType nELMappingAIType) {
        int i = nELMappingAIType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
