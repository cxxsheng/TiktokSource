package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum NLECompileLevel {
    NLECompileLevelReencode(0),
    NLECompileLevelRemux(1),
    NLECompileLevelCopyWithMetadata(2),
    NLECompileLevelCopy(3),
    NLECompileLevelConcatWithMetadata(4),
    NLECompileLevelUploadDirectly(5);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLECompileLevel swigToEnum(int i) {
        NLECompileLevel[] nLECompileLevelArr = (NLECompileLevel[]) NLECompileLevel.class.getEnumConstants();
        if (i < nLECompileLevelArr.length && i >= 0) {
            NLECompileLevel nLECompileLevel = nLECompileLevelArr[i];
            if (nLECompileLevel.swigValue == i) {
                return nLECompileLevel;
            }
        }
        for (NLECompileLevel nLECompileLevel2 : nLECompileLevelArr) {
            if (nLECompileLevel2.swigValue == i) {
                return nLECompileLevel2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLECompileLevel.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLECompileLevel() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLECompileLevel(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLECompileLevel(NLECompileLevel nLECompileLevel) {
        int i = nLECompileLevel.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
