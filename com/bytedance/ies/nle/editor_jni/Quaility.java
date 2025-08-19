package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum Quaility {
    Q480P(1),
    Q720P(2),
    Q1080P(3),
    Q1440P(4),
    Q2160P(5);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static Quaility swigToEnum(int i) {
        Quaility[] quailityArr = (Quaility[]) Quaility.class.getEnumConstants();
        if (i < quailityArr.length && i >= 0) {
            Quaility quaility = quailityArr[i];
            if (quaility.swigValue == i) {
                return quaility;
            }
        }
        for (Quaility quaility2 : quailityArr) {
            if (quaility2.swigValue == i) {
                return quaility2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(Quaility.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    Quaility() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    Quaility(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    Quaility(Quaility quaility) {
        int i = quaility.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
