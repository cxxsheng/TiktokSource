package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLERenderResourceType {
    NONE(0),
    AUDIO(1),
    VIDEO(2),
    STICKER(3),
    EFFECT(4),
    FILTER(5),
    TRANSITION(6),
    VIDEO_ANIMATION(7);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLERenderResourceType swigToEnum(int i) {
        NLERenderResourceType[] nLERenderResourceTypeArr = (NLERenderResourceType[]) NLERenderResourceType.class.getEnumConstants();
        if (i < nLERenderResourceTypeArr.length && i >= 0) {
            NLERenderResourceType nLERenderResourceType = nLERenderResourceTypeArr[i];
            if (nLERenderResourceType.swigValue == i) {
                return nLERenderResourceType;
            }
        }
        for (NLERenderResourceType nLERenderResourceType2 : nLERenderResourceTypeArr) {
            if (nLERenderResourceType2.swigValue == i) {
                return nLERenderResourceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLERenderResourceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLERenderResourceType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLERenderResourceType(NLERenderResourceType nLERenderResourceType) {
        int i = nLERenderResourceType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLERenderResourceType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
